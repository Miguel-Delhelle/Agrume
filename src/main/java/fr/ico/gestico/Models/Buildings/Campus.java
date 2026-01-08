package fr.ico.gestico.Models.Buildings;

import fr.ico.gestico.Models.Geo.Localisation;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.Set;
import java.util.TreeSet;

@Entity
public class Campus {

    @Id
    private String nomCampus;
    private String ville;
    @OneToMany
    private Set<Batiment> batiments = new TreeSet<Batiment>();
    //Localisation localisation;

    private Campus() {
    }

    public Campus(String nomCampus, String ville) {
        this.nomCampus = nomCampus;
        this.ville = ville;
    }

    public Campus(String nomCampus, String ville, Set<Batiment> batiments) {
        this.nomCampus = nomCampus;
        this.ville = ville;
        this.batiments = batiments;
    }

    public String getNomCampus() {
        return nomCampus;
    }

    public void setNomCampus(String nomCampus) {
        this.nomCampus = nomCampus;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public Set<Batiment> getBatiments() {
        return new TreeSet<>(batiments);
    }

    public void addBatiment(Batiment batiments) {
        this.batiments.add(batiments);
    }
}
