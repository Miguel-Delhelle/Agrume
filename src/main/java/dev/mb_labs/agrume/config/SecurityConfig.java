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
                // 1. PRESERVE EXISTING CONFIG (Crucial for H2 & Dev)
                .csrf(csrf -> csrf.disable()) // Keep disabled for now as per your setup
                .headers(headers -> headers.frameOptions(frame -> frame.disable())) // Autorise H2 console

                // 2. DEFINE ACCESS RULES
                .authorizeHttpRequests(auth -> auth
                        // Static resources (Tailwind, CSS, JS) & H2 Console
                        .requestMatchers("/css/**", "/js/**", "/images/**", "/assets/**", "/h2-console/**").permitAll()

                        // Public pages (Login, Index)
                        .requestMatchers("/", "/login", "/index.html").permitAll()

                        // --- NEW ROLE LOGIC ---
                        // Only ADMIN and MANAGER can Create/Edit/Delete
                        .requestMatchers("/campuses/new", "/campuses/save", "/campuses/*/delete", "/campuses/*/edit")
                        .hasAnyRole("ADMINISTRATOR", "MANAGER")

                        // Everyone (including Students) can View the list
                        .requestMatchers("/campuses", "/campuses/**")
                        .hasAnyRole("ADMINISTRATOR", "MANAGER", "PROFESSOR", "STUDENT")

                        // Lock down everything else
                        .anyRequest().authenticated()
                )

                // 3. ENABLE LOGIN FORM
                .formLogin(form -> form
                        // .loginPage("/login") // Commented out: uses default Spring login page for now
                        .defaultSuccessUrl("/campuses", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/")
                        .permitAll()
                );

        return http.build();
    }

    // TEMPORARY: Hardcoded users to test your UI roles immediately
    // Remove this bean once we link 'UserDetailsService' to your database 'user_' table later.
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