package dev.mb_labs.agrume.model.user;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("GESTIONNAIRE")
public class Manager extends User {

    private Manager(){
        super();
    }

    public Manager(String nom, String prenom, String mail, String hashedPassword) {
        super(Role.Manager,nom, prenom, mail, hashedPassword);
    }

}
