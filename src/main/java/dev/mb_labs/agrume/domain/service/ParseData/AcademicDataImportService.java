package dev.mb_labs.agrume.domain.service.ParseData;

import dev.mb_labs.agrume.domain.service.ParseData.IcsData.IcsData;
import dev.mb_labs.agrume.domain.service.ParseData.IcsFilesHandler.IcsFilesHandler;
import dev.mb_labs.agrume.domain.service.ParseData.IcsFilesHandler.IcsFilesHandlerSys;
import dev.mb_labs.agrume.domain.service.user.UserServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Set;

@Service
public class AcademicDataImportService {

    private static final Logger logger = LoggerFactory.getLogger(AcademicDataImportService.class);

    private final ExtractIcsDataService extractIcsDataService;
    private final IcsDataToDomainPersist persister;
    private final UserServiceImpl userService;

    // Valeur par défaut "delweb.fr" si non présent dans yaml
    @Value("${app.mail.domain:delweb.fr}")
    private String mailDomain;

    public AcademicDataImportService(ExtractIcsDataService extractIcsDataService,
                                     IcsDataToDomainPersist persister,
                                     UserServiceImpl userService) {
        this.extractIcsDataService = extractIcsDataService;
        this.persister = persister;
        this.userService = userService;
    }

    @Transactional
    public void importFromLocalFile(String filePath) {
        try {
            IcsFilesHandler filesHandler = new IcsFilesHandlerSys(filePath);
            if (!Files.exists(filesHandler.getPath())) {
                logger.error("Fichier ICS introuvable : {}", filePath);
                return;
            }

            // 1. Extraction
            ArrayList<String> rawBlocks = extractIcsDataService.extractIcs(filesHandler);

            // 2. Parsing
            Set<IcsData> icsDataSet = extractIcsDataService.findData(rawBlocks);

            // 3. Conversion vers le Domaine (En mémoire)
            // C'est ici que les objets sont créés avec des données partielles
            IcsDataToDomain domainConverter = new IcsDataToDomain(icsDataSet, userService, mailDomain);

            // 4. Persistance (Avec correction des données manquantes "INCONNU")
            persister.persist(domainConverter);

        } catch (IOException e) {
            logger.error("Erreur lecture fichier", e);
        } catch (Exception e) {
            logger.error("Erreur import global", e);
            throw e; // Relancer pour rollback la transaction
        }
    }
}