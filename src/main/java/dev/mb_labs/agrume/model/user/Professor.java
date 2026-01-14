package dev.mb_labs.agrume.model.user;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ENSEIGNANT")
public class Professor extends User {

    private Professor() {
        super();
    }

    public Professor(String nom, String prenom, String mail, String hashedPassword) {
        super(Role.Professor,nom, prenom, mail, hashedPassword);
    }
}
