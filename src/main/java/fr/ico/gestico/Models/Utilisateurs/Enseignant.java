package fr.ico.gestico.Models.Utilisateurs;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ENSEIGNANT")
public class Enseignant extends Utilisateur {

    private Enseignant() {
        super();
    }

    public Enseignant(String nom, String prenom, String mail, String hashedPassword) {
        super(Role.ENSEIGNANT,nom, prenom, mail, hashedPassword);
    }
}
