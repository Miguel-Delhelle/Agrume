package fr.ico.gestico.Models.Compo;

import fr.ico.gestico.Models.Utilisateurs.Enseignant;
import jakarta.persistence.OneToMany;

import java.util.Set;
import java.util.TreeSet;

public class Enseignement {
    private String codeUE;
    private String nom;

    @OneToMany
    private Set<Enseignant> enseignants = new TreeSet<Enseignant>();
}
