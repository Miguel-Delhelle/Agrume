package fr.ico.gestico.Models.Utilisateurs;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ETUDIANT")
public class Etudiant extends Utilisateur {

    private Etudiant(){
        super();
    }

    public Etudiant(String nom, String prenom, String mail,String hashedPassword) {
        super(Role.ETUDIANT,nom, prenom, mail,hashedPassword);
    }
}
