package dev.mb_labs.agrume.domain.security;

import dev.mb_labs.agrume.data.repository.user.UserRepository;
import dev.mb_labs.agrume.domain.model.user.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // 1. Find user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        // 2. Convert to Spring Security User
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getEMail())
                .password(user.getHashedPassword())
                // FIX: Add .toUpperCase() here!
                .roles(user.getRole().name().toUpperCase())
                .build();
    }
}