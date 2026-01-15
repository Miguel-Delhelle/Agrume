package dev.mb_labs.agrume;

import dev.mb_labs.agrume.domain.model.user.Role;
import dev.mb_labs.agrume.data.repository.user.UserRepository;
import dev.mb_labs.agrume.domain.service.ParseData.IcsFilesHandler.IcsFilesHandler;
import dev.mb_labs.agrume.domain.service.ParseData.IcsFilesHandler.IcsFilesHandlerSys;
import dev.mb_labs.agrume.domain.service.ParseData.ParsingDataService;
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

    @Bean
    @Profile("dev")
    public CommandLineRunner demo() {
        return args -> {

            ParsingDataService parsingDataService = new ParsingDataService();
            IcsFilesHandler filesHandler = new IcsFilesHandlerSys("/home/miguel/tmp/testcal/calM1_M2_Ico.ics");
            List<String> stringList = parsingDataService.extractIcs(filesHandler);
            parsingDataService.findData(stringList)
                    .stream()
                    .forEach(System.out::println);;
            //System.out.println(new DescriptionData("\\n#VERIFIE#06/11/2025##TRANSFERE#3755224#16/11/2025#\\nM2 INFORMATIQUE - ICO\\nAlgorithmique et complexité\\nGIROUDEAU   RODOLPHE\\nTransféré\\n(Exported :13/01/2026 13:02)\\n"));

            utilisateursRepository.save(userServiceImpl.createUser(
                    Role.Administrator,
                    "Delhelle",
                    "Miguel",
                    "miguel.delhelle@etu.umontpellier.fr",
                    "k76"));
        };
    }

}
