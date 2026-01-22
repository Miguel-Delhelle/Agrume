package dev.mb_labs.agrume.security;

import dev.mb_labs.agrume.domain.model.user.User;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collections;

public class AgrumeUserDetails extends org.springframework.security.core.userdetails.User {

    private final String firstName;
    private final String lastName;

    public AgrumeUserDetails(User user) {
        super(user.getEmail(),
                user.getHashedPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.getRole().name().toUpperCase())));
        this.firstName = user.getFirstName();
        this.lastName = user.getLastName();
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}