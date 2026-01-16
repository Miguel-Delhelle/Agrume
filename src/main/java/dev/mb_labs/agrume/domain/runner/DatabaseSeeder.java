package dev.mb_labs.agrume.domain.runner;

import dev.mb_labs.agrume.domain.model.user.Role;
import dev.mb_labs.agrume.domain.model.user.User;
import dev.mb_labs.agrume.data.repository.user.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DatabaseSeeder {

    @Bean
    CommandLineRunner initDatabase(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.count() == 0) {
                User admin = new User("Super", "Admin", Role.Administrator, "admin@agrume.dev", encoder.encode("admin123"));
                repo.save(admin);

                User manager = new User("John", "Manager", Role.Manager, "manager@agrume.dev", encoder.encode("manager123"));
                repo.save(manager);

                System.out.println("Default users created: admin@agrume.dev / admin123");
            }
        };
    }
}