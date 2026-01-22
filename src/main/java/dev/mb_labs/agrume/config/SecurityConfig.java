package dev.mb_labs.agrume.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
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
                        .requestMatchers("/css/**", "/js/**", "/images/**", "/assets/**", "/h2-console/**", "/error").permitAll()

                        //public pages (home, sign-in, sign-up, register action)
                        .requestMatchers("/", "/home", "/sign-in", "/sign-up", "/register").permitAll()

                        //only ADMIN can access user management
                        .requestMatchers("/users/**").hasRole("ADMINISTRATOR")

                        //only ADMIN and MANAGER can create/edit/delete resources
                        //this generic pattern covers campuses, buildings, and spaces
                        .requestMatchers("/**/new", "/**/save", "/**/delete", "/**/edit")
                        .hasAnyRole("ADMINISTRATOR", "MANAGER")

                        //everyone (including students) can view the dashboard and resource lists
                        .requestMatchers("/dashboard", "/campuses/**", "/buildings/**", "/spaces/**")
                        .hasAnyRole("ADMINISTRATOR", "MANAGER", "PROFESSOR", "STUDENT")

                        .anyRequest().authenticated()
                )

                //enable login form
                .formLogin(form -> form
                        .loginPage("/sign-in") //custom login page
                        .loginProcessingUrl("/perform_login") //endpoint provided by spring security
                        .defaultSuccessUrl("/dashboard", true)
                        .failureUrl("/sign-in?error=true")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                        .permitAll()
                );

        return http.build();
    }

    //InMemoryUserDetailsManager bean removed to allow database authentication
}