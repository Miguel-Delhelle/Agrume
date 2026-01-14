package dev.mb_labs.agrume.model.user;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ADMINISTRATEUR")
public class Administrator extends User {

    private Administrator() {
        super();
    }

    public Administrator(String nom, String prenom, String mail, String hashedPassword) {
        super(Role.ADMINISTRATOR,nom, prenom, mail, hashedPassword);
    }
}
