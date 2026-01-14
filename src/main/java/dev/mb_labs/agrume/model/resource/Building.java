package dev.mb_labs.agrume.model.resource;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.util.Set;
import java.util.TreeSet;

@Entity
public class Building {

    @Id
    private String codeBatiment;
    private int anneeConstruction;

    @ManyToOne
    private Campus campusParent;

    @OneToMany
    private Set<Room> rooms = new TreeSet<Room>();

    private Building() {
    }

    public Building(String codeBatiment, int anneeConstruction, Campus campusParent, Set<Room> rooms) {
        this.codeBatiment = codeBatiment;
        this.anneeConstruction = anneeConstruction;
        this.campusParent = campusParent;
        this.rooms = rooms;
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

    public Set<Room> getSalles() {
        return rooms;
    }

    public void setSalles(Set<Room> rooms) {
        this.rooms = rooms;
    }
}
