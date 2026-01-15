package dev.mb_labs.agrume.domain.model.resource;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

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
}