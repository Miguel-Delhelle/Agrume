package dev.mb_labs.agrume.runner;


import dev.mb_labs.agrume.data.repository.user.UserRepository;
import dev.mb_labs.agrume.domain.model.user.Role;
import dev.mb_labs.agrume.domain.model.user.User;
import dev.mb_labs.agrume.service.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatabaseSeeder {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository repo;

}