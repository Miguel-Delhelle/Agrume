package dev.mb_labs.agrume.domain.model.user;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Administrator")
public class Administrator extends User {

    public Administrator() {
        super(Role.Administrator);
    }

    public Administrator(String firstName, String lastName) {
        super(firstName, lastName, Role.Administrator);
    }

    public Administrator(String firstName, String lastName, String email, String hashedPassword) {
        super(firstName, lastName, Role.Administrator, email, hashedPassword);
    }
}
