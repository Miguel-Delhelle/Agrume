package fr.ico.gestico.Models.Compo;

import fr.ico.gestico.Models.Utilisateurs.Enseignant;
import jakarta.persistence.OneToOne;

public class Composante {

    private String acronyme;
    private String nom;

    @OneToOne
    private Enseignant responsable;

}
