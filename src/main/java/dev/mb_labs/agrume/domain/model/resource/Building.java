package dev.mb_labs.agrume.domain.model.resource;

import dev.mb_labs.agrume.domain.model.academic.Department;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "building")
public class Building implements Comparable<Building>{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String code;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BuildingType type;


    private int yearOfConstruction;

    @ManyToOne
    @JoinColumn(name = "campus_id")
    private Campus campus;

    @OneToMany(mappedBy = "building", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Space> spaces = new HashSet<Space>();

    @ManyToMany(mappedBy = "buildings")
    private Set<Department> departments = new HashSet<>();



    public Building() {
    }

    public Building(String name, String code, BuildingType type, int yearOfConstruction, Campus campus, Set<Space> spaces) {
        this.name = name;
        this.code = code;
        this.type = type;
        this.yearOfConstruction = yearOfConstruction;
        this.campus = campus;
        this.spaces = spaces;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getYearOfConstruction() {
        return yearOfConstruction;
    }

    public void setYearOfConstruction(int yearOfConstruction) {
        this.yearOfConstruction = yearOfConstruction;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BuildingType getType() {
        return type;
    }

    public void setType(BuildingType type) {
        this.type = type;
    }



    public Campus getCampus() {
        return campus;
    }

    public void setCampus(Campus campus) {
        this.campus = campus;
    }

    public Set<Space> getSpaces() {
        return spaces;
    }

    public void setSpaces(Set<Space> spaces) {
        this.spaces = spaces;
    }

    public void addSpace(Space space) {
        this.spaces.add(space);
    }

    public Set<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(Set<Department> departments) {
        this.departments = departments;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Building building = (Building) o;
        return id == building.id && yearOfConstruction == building.yearOfConstruction && Objects.equals(name, building.name) && Objects.equals(code, building.code) && type == building.type && Objects.equals(campus, building.campus) && Objects.equals(spaces, building.spaces) && Objects.equals(departments, building.departments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, code, type, yearOfConstruction, campus, spaces, departments);
    }

    @Override
    public int compareTo(Building o) {
        return 0;
    }


}
