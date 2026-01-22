package dev.mb_labs.agrume.domain.model.resource;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.Objects;

@Entity
@DiscriminatorValue("ROOM") //matches the value in the 'category' column
public class Room extends Space {

    @Column(name = "wheelchair_access")
    private boolean wheelchairAccess;


    public boolean isWheelchairAccessible() {
        return wheelchairAccess;
    }

    public void setWheelchairAccess(boolean wheelchairAccessible) {
        this.wheelchairAccess = wheelchairAccessible;
    }

    public boolean getWheelchairAccess() {
        return this.wheelchairAccess;
    }

    public Room() {
        super();
    }

    public Room(int number, int floor, SpaceType type, Integer capacity, String note, String location, Building building, boolean wheelchairAccess) {
        super(number, floor, type, capacity, note, location, building);
        this.setWheelchairAccess(wheelchairAccess);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return wheelchairAccess == room.wheelchairAccess;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(wheelchairAccess);
    }

}