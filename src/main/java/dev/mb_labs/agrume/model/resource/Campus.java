package dev.mb_labs.agrume.model.resource;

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
    private Set<Building> buildings = new TreeSet<Building>();
    //Localisation localisation;

    private Campus() {
    }

    public Campus(String nomCampus, String ville) {
        this.nomCampus = nomCampus;
        this.ville = ville;
    }

    public Campus(String nomCampus, String ville, Set<Building> buildings) {
        this.nomCampus = nomCampus;
        this.ville = ville;
        this.buildings = buildings;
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

    public Set<Building> getBatiments() {
        return new TreeSet<>(buildings);
    }

    public void addBatiment(Building batiments) {
        this.buildings.add(batiments);
    }
}
