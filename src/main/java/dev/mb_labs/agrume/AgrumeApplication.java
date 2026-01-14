package dev.mb_labs.agrume;

import dev.mb_labs.agrume.model.user.Role;
import dev.mb_labs.agrume.repository.user.UserRepository;
import dev.mb_labs.agrume.service.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AgrumeApplication {

    @Autowired
    UserService userService;

    @Autowired
    UserRepository utilisateursRepository;

    public static void main(String[] args) {
        SpringApplication.run(AgrumeApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo() {
        return args -> {
            utilisateursRepository.save(userService.createUser(
                    Role.Student,
                    "Delhelle",
                    "Miguel",
                    "miguel.delhelle@etu.umontpellier.fr",
                    "k76"));
        };
    }

}
