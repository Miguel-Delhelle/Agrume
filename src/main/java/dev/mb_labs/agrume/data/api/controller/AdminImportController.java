package dev.mb_labs.agrume.data.api.controller;

import dev.mb_labs.agrume.domain.service.ParseData.AcademicDataImportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
@RequestMapping("/admin/import")
public class AdminImportController {

    private static final Logger logger = LoggerFactory.getLogger(AdminImportController.class);
    private final AcademicDataImportService importService;

    public AdminImportController(AcademicDataImportService importService) {
        this.importService = importService;
    }

    @PostMapping("/ics")
    public String uploadIcsFile(@RequestParam("file") MultipartFile file, RedirectAttributes redirectAttributes) {

        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Veuillez sélectionner un fichier.");
            return "redirect:/dashboard";
        }

        // On utilise le dossier temporaire système (/tmp ou C:\Users\...\AppData\Local\Temp)
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        String filename = "import-" + timestamp + ".ics";
        Path tempPath = Paths.get(System.getProperty("java.io.tmpdir"), filename);

        try {
            logger.info("Réception du fichier ICS, sauvegarde temporaire vers : {}", tempPath);
            Files.copy(file.getInputStream(), tempPath, StandardCopyOption.REPLACE_EXISTING);

            // Lancement du service d'importation
            importService.importFromLocalFile(tempPath.toString());

            redirectAttributes.addFlashAttribute("success", "Importation réussie ! Les données ont été mises à jour.");

        } catch (Exception e) {
            logger.error("Echec de l'importation", e);
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'importation : " + e.getMessage());
        } finally {
            // Nettoyage impératif
            try {
                Files.deleteIfExists(tempPath);
                logger.info("Fichier temporaire supprimé.");
            } catch (IOException ex) {
                logger.warn("Impossible de supprimer le fichier temporaire : {}", tempPath);
            }
        }

        return "redirect:/dashboard";
    }
}