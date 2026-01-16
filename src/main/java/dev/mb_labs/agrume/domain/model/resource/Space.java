package dev.mb_labs.agrume.domain.model.resource;

import jakarta.persistence.*;

@Entity
@Table(name = "space")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(
        name = "category",
        discriminatorType = DiscriminatorType.STRING
)
public abstract class Space {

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
}
