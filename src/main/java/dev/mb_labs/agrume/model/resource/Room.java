package dev.mb_labs.agrume.model.resource;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Room {

    @Id
    private String id;

    private int numeroSalle;

    @ManyToOne
    @JoinColumn(name = "batiment_code_batiment")
    private Building building;
    private Integer capacite;
    private SpaceType spaceType;
    private int etage;

    public Room() {
    }

    public Room(int numeroSalle, Building building, Integer capacite, SpaceType spaceType, int etage) {
        this.numeroSalle = numeroSalle;
        this.capacite = capacite;
        this.spaceType = spaceType;
        this.etage = etage;
        this.building = building;
        this.setId();
    }

    public void setId() {
        String newID = this.getBatiment().getCodeBatiment()+"_"+this.numeroSalle;
        this.id = newID;
    }
    public void setId(Building building, int numeroSalle) {
        String newID = building +"_"+numeroSalle;
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public int getNumeroSalle() {
        return numeroSalle;
    }

    public void setNumeroSalle(int numeroSalle) {
        this.numeroSalle = numeroSalle;
    }

    public Integer getCapacite() {
        return capacite;
    }

    public void setCapacite(Integer capacite) {
        this.capacite = capacite;
    }

    public SpaceType getTypeSalle() {
        return spaceType;
    }

    public void setTypeSalle(SpaceType spaceType) {
        this.spaceType = spaceType;
    }

    public int getEtage() {
        return etage;
    }

    public void setEtage(int etage) {
        this.etage = etage;
    }

    public Building getBatiment() {
        return building;
    }

    public void setBatiment(Building building) {
        this.building = building;
    }

}
