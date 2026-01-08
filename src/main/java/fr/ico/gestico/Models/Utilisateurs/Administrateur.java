package fr.ico.gestico.Models.Utilisateurs;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ADMINISTRATEUR")
public class Administrateur extends Utilisateur {

    private Administrateur() {
        super();
    }

    public Administrateur(String nom, String prenom, String mail, String hashedPassword) {
        super(Role.ADMINISTRATEUR,nom, prenom, mail, hashedPassword);
    }
}
