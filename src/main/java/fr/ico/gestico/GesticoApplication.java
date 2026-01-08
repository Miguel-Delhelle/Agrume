package fr.ico.gestico;

import fr.ico.gestico.Models.Utilisateurs.Role;
import fr.ico.gestico.Repository.UtilisateursRepository;
import fr.ico.gestico.Service.Utilisateurs.UtilisateursService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GesticoApplication {

    @Autowired
    UtilisateursService utilisateursService;

    @Autowired
    UtilisateursRepository utilisateursRepository;

    public static void main(String[] args) {SpringApplication.run(GesticoApplication.class, args);}

    @Bean
    public CommandLineRunner demo() {
        return args -> {
            utilisateursRepository.save(utilisateursService.createUser(
                    Role.ETUDIANT,
                    "Delhelle",
                    "Miguel",
                    "miguel.delhelle@etu.umontpellier.fr",
                    "k76"));
        };
    }

}
