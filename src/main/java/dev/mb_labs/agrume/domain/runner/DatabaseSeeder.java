package dev.mb_labs.agrume.domain.runner;

import dev.mb_labs.agrume.domain.model.user.Role;
import dev.mb_labs.agrume.domain.model.user.User;
import dev.mb_labs.agrume.data.repository.user.UserRepository;
import dev.mb_labs.agrume.domain.service.user.UserService;
import dev.mb_labs.agrume.domain.service.user.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DatabaseSeeder {

    @Autowired
    private UserServiceImpl userService;

    @Bean
    CommandLineRunner initDatabase(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.count() == 0) {
                User admin = userService.createUser(Role.Administrator,"Super", "Admin", "admin@agrume.dev", "admin123");
                userService.register(admin, "ADMINISTRATOR");

                User manager = userService.createUser( Role.Manager,"John", "Manager", "manager@agrume.dev", "admin123");
                userService.register(manager, "MANAGER");

                System.out.println("Default users created: admin@agrume.dev / admin123");
            }
        };
    }
}