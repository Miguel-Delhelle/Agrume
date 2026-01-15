package dev.mb_labs.agrume;

import dev.mb_labs.agrume.domain.model.user.Role;
import dev.mb_labs.agrume.data.repository.user.UserRepository;
import dev.mb_labs.agrume.domain.service.user.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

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
    public CommandLineRunner demo() {
        return args -> {
            utilisateursRepository.save(userServiceImpl.createUser(
                    Role.Student,
                    "Delhelle",
                    "Miguel",
                    "miguel.delhelle@etu.umontpellier.fr",
                    "k76"));
        };
    }

}
