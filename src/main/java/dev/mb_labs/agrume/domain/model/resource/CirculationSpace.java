package dev.mb_labs.agrume.domain.model.resource;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.Objects;

@Entity
@DiscriminatorValue("CIRCULATION")
public class CirculationSpace extends Space {
    @Column(name = "surface_area")
    private double surfaceArea;


    public double getSurfaceArea() {
        return surfaceArea;
    }

    public void setSurfaceArea(double surfaceArea) {
        this.surfaceArea = surfaceArea;
    }


    public CirculationSpace() {
        super();
    }

    public CirculationSpace(int number, int floor, SpaceType type, Integer capacity, String note, String location, Building building, double surfaceArea) {
        super(number, floor, type, capacity, note, location, building);
        this.setSurfaceArea(surfaceArea);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CirculationSpace that = (CirculationSpace) o;
        return Double.compare(surfaceArea, that.surfaceArea) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(surfaceArea);
    }
}