package dev.mb_labs.agrume.domain.model.user;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Manager")
public class Manager extends User {

    public Manager() {
        super(Role.Manager);
    }

    public Manager(String firstName, String lastName) {
        super(firstName, lastName, Role.Manager);
    }

    public Manager(String firstName, String lastName, String email, String hashedPassword) {
        super(firstName, lastName, Role.Manager, email, hashedPassword);
    }

}
