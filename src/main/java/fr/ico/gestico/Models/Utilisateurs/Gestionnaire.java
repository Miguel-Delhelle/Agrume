package fr.ico.gestico.Models.Utilisateurs;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("GESTIONNAIRE")
public class Gestionnaire extends Utilisateur {

    private Gestionnaire(){
        super();
    }

    public Gestionnaire(String nom, String prenom, String mail, String hashedPassword) {
        super(Role.GESTIONNAIRE,nom, prenom, mail, hashedPassword);
    }

}
