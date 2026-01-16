package dev.mb_labs.agrume.domain.model.resource;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "space")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(
        name = "category",
        discriminatorType = DiscriminatorType.STRING
)
public abstract class Space{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int number;
    private int floor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SpaceType type;

    private Integer capacity;
    private String note;
    private String location;

    @ManyToOne
    @JoinColumn(name = "building_id")
    private Building building;

    public Space() {
    }

    public Space(int number, int floor, SpaceType type, Integer capacity, String note, String location, Building building) {
        this.number = number;
        this.capacity = capacity;
        this.type = type;
        this.floor = floor;
        this.building = building;
        this.note = note;
        this.location = location;
    }



    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public SpaceType getTypeSalle() {
        return type;
    }

    public void setTypeSalle(SpaceType spaceType) {
        this.type = spaceType;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Building getBuilding() {
        return building;
    }

    public void setBuilding(Building building) {
        this.building = building;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Space space = (Space) o;
        return id == space.id && number == space.number && floor == space.floor && type == space.type && Objects.equals(capacity, space.capacity) && Objects.equals(note, space.note) && Objects.equals(location, space.location) && Objects.equals(building, space.building);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, number, floor, type, capacity, note, location, building);
    }

    @Override
    public String toString() {
        return "Space{" +
                "id=" + id +
                ", number=" + number +
                ", floor=" + floor +
                ", type=" + type +
                ", capacity=" + capacity +
                ", note='" + note + '\'' +
                ", location='" + location + '\'' +
                ", building=" + building +
                '}';
    }
}
