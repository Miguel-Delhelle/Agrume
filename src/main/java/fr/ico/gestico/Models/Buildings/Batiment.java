package fr.ico.gestico.Models.Buildings;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.util.Set;
import java.util.TreeSet;

@Entity
public class Batiment {

    @Id
    private String codeBatiment;
    private int anneeConstruction;

    @ManyToOne
    private Campus campusParent;

    @OneToMany
    private Set<Salle> salles = new TreeSet<Salle>();

    private Batiment() {
    }

    public Batiment(String codeBatiment, int anneeConstruction, Campus campusParent, Set<Salle> salles) {
        this.codeBatiment = codeBatiment;
        this.anneeConstruction = anneeConstruction;
        this.campusParent = campusParent;
        this.salles = salles;
    }

    public String getCodeBatiment() {
        return codeBatiment;
    }

    public void setCodeBatiment(String codeBatiment) {
        this.codeBatiment = codeBatiment;
    }

    public int getAnneeConstruction() {
        return anneeConstruction;
    }

    public void setAnneeConstruction(int anneeConstruction) {
        this.anneeConstruction = anneeConstruction;
    }

    public Campus getCampusParent() {
        return campusParent;
    }

    public void setCampusParent(Campus campusParent) {
        this.campusParent = campusParent;
    }

    public Set<Salle> getSalles() {
        return salles;
    }

    public void setSalles(Set<Salle> salles) {
        this.salles = salles;
    }
}
