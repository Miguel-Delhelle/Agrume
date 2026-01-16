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

                        //public pages (home, sign-in, sign-up)
                        .requestMatchers("/", "/home", "/sign-in", "/sign-up").permitAll()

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