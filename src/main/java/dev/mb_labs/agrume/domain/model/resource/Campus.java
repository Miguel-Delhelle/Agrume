package dev.mb_labs.agrume.domain.model.resource;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "campus")
public class Campus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String city;
    private String location;
    private double latitude;
    private double longitude;

    @OneToMany(mappedBy = "campus", cascade = CascadeType.ALL)
    private Set<Building> buildings = new HashSet<Building>();


    public Campus() {
    }

    public Campus(String name, String city, String location) {
        this.name = name;
        this.city = city;
        this.location = location;
    }

    public Campus(String name, String city, String location, double latitude, double longitude, Set<Building> buildings) {
        this.name = name;
        this.city = city;
        this.location = location;
        this.latitude = latitude;
        this.longitude = longitude;
        this.buildings = buildings;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }



    public Set<Building> getBuildings() {
        return buildings;
    }

    public void addBuilding(Building building) {
        this.buildings.add(building);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Campus campus = (Campus) o;
        return id == campus.id && Double.compare(latitude, campus.latitude) == 0 && Double.compare(longitude, campus.longitude) == 0 && Objects.equals(name, campus.name) && Objects.equals(city, campus.city) && Objects.equals(location, campus.location) && Objects.equals(buildings, campus.buildings);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, city, location, latitude, longitude, buildings);
    }
}
