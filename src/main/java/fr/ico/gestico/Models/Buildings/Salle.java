package fr.ico.gestico.Models.Buildings;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Salle {

    @Id
    private String id;

    private int numeroSalle;

    @ManyToOne
    @JoinColumn(name = "batiment_code_batiment")
    private Batiment batiment;
    private Integer capacite;
    private TypeSalle typeSalle;
    private int etage;

    public Salle() {
    }

    public Salle(int numeroSalle, Batiment batiment, Integer capacite, TypeSalle typeSalle, int etage) {
        this.numeroSalle = numeroSalle;
        this.capacite = capacite;
        this.typeSalle = typeSalle;
        this.etage = etage;
        this.batiment = batiment;
        this.setId();
    }

    public void setId() {
        String newID = this.getBatiment().getCodeBatiment()+"_"+this.numeroSalle;
        this.id = newID;
    }
    public void setId(Batiment batiment,int numeroSalle) {
        String newID = batiment+"_"+numeroSalle;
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

    public TypeSalle getTypeSalle() {
        return typeSalle;
    }

    public void setTypeSalle(TypeSalle typeSalle) {
        this.typeSalle = typeSalle;
    }

    public int getEtage() {
        return etage;
    }

    public void setEtage(int etage) {
        this.etage = etage;
    }

    public Batiment getBatiment() {
        return batiment;
    }

    public void setBatiment(Batiment batiment) {
        this.batiment = batiment;
    }

}
