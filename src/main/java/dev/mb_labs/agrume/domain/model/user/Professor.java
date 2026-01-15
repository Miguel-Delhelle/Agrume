package dev.mb_labs.agrume.domain.model.user;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Professor")
public class Professor extends User {

    public Professor() {
        super(Role.Professor);
    }

    public Professor(String firstName, String lastName) {
        super(firstName, lastName, Role.Professor);
    }

    public Professor(String firstName, String lastName, String email, String hashedPassword) {
        super(firstName, lastName, Role.Professor, email, hashedPassword);
    }
}
