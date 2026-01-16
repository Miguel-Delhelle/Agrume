package dev.mb_labs.agrume.domain.model.resource;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.Objects;

@Entity
@DiscriminatorValue("TECHNICAL")
public class TechnicalSpace extends Space {

    private boolean restricted;


    public boolean isRestricted() {
        return restricted;
    }

    public void setRestricted(boolean restricted) {
        this.restricted = restricted;
    }


    public TechnicalSpace() {
        super();
    }

    public TechnicalSpace(int number, int floor, SpaceType type, Integer capacity, String note, String location, Building building, boolean restricted) {
        super(number, floor, type, capacity, note, location, building);
        this.setRestricted(restricted);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        TechnicalSpace that = (TechnicalSpace) o;
        return restricted == that.restricted;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), restricted);
    }
}