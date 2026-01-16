package dev.mb_labs.agrume.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .headers(headers -> headers.frameOptions(frame -> frame.disable())) //authorize H2 console

                //access rules
                .authorizeHttpRequests(auth -> auth
                        //static resources (Tailwind, CSS, JS) and H2 console
                        .requestMatchers("/css/**", "/js/**", "/images/**", "/assets/**", "/h2-console/**").permitAll()

                        //public pages (login, index)
                        .requestMatchers("/", "/login", "/index.html").permitAll()

                        //only ADMIN and MANAGER can create/edit/delete
                        .requestMatchers("/campuses/new", "/campuses/save", "/campuses/*/delete", "/campuses/*/edit")
                        .hasAnyRole("ADMINISTRATOR", "MANAGER")

                        //everyone (including students) can view the list
                        .requestMatchers("/campuses", "/campuses/**")
                        .hasAnyRole("ADMINISTRATOR", "MANAGER", "PROFESSOR", "STUDENT")

                        .anyRequest().authenticated()
                )

                //enable login form
                .formLogin(form -> form
                        // .loginPage("/login") //uses default Spring login page for now
                        .defaultSuccessUrl("/campuses", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/")
                        .permitAll()
                );

        return http.build();
    }

    //temporary: hardcoded users to test UIs with roles
    //will be removed once we link a User service to the database "user_" table later.
    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        UserDetails admin = User.withUsername("admin")
                .password(passwordEncoder().encode("admin123"))
                .roles("ADMINISTRATOR")
                .build();

        UserDetails manager = User.withUsername("manager")
                .password(passwordEncoder().encode("manager123"))
                .roles("MANAGER")
                .build();

        UserDetails student = User.withUsername("student")
                .password(passwordEncoder().encode("student123"))
                .roles("STUDENT")
                .build();

        return new InMemoryUserDetailsManager(admin, manager, student);
    }
}