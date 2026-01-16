package dev.mb_labs.agrume;

import dev.mb_labs.agrume.domain.model.user.Role;
import dev.mb_labs.agrume.data.repository.user.UserRepository;
import dev.mb_labs.agrume.domain.service.ParseData.AcademicDataImportService;
import dev.mb_labs.agrume.domain.service.ParseData.IcsFilesHandler.IcsFilesHandler;
import dev.mb_labs.agrume.domain.service.ParseData.IcsFilesHandler.IcsFilesHandlerSys;
import dev.mb_labs.agrume.domain.service.ParseData.IcsDataToDomain;
import dev.mb_labs.agrume.domain.service.ParseData.ExtractIcsDataService;
import dev.mb_labs.agrume.domain.service.user.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import java.util.List;

@SpringBootApplication
public class AgrumeApplication {

    @Autowired
    UserServiceImpl userServiceImpl;

    @Autowired
    UserRepository utilisateursRepository;

    public static void main(String[] args) {
        SpringApplication.run(AgrumeApplication.class, args);
    }

//    @Profile("dev")
//    @Bean
//    public CommandLineRunner demo(AcademicDataImportService importService) {
//        return args -> {
//
//            //importService.importFromLocalFile("./calM1_M2_Ico.ics");
////            ExtractIcsDataService parsingDataService = new ExtractIcsDataService();
////            IcsFilesHandler filesHandler = new IcsFilesHandlerSys("./calM1_M2_Ico.ics");
////            List<String> stringList = parsingDataService.extractIcs(filesHandler);
////
//////            System.out.println("Start Parse ICS");
////            IcsDataToDomain toDomain = new IcsDataToDomain(parsingDataService.findData(stringList),userServiceImpl,"delweb.fr");
//////
//            //System.out.println(new DescriptionData("\\n#VERIFIE#06/11/2025##TRANSFERE#3755224#16/11/2025#\\nM2 INFORMATIQUE - ICO\\nAlgorithmique et complexité\\nGIROUDEAU   RODOLPHE\\nTransféré\\n(Exported :13/01/2026 13:02)\\n"));
//
//            utilisateursRepository.save(userServiceImpl.createUser(
//                    Role.Administrator,
//                    "Delhelle",
//                    "Miguel",
//                    "miguel.delhelle@etu.umontpellier.fr",
//                    "edah7phieleiNu1ooroP"));
//        };
  //  }

}
