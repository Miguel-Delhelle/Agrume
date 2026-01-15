package dev.mb_labs.agrume.dto.resource.request;

import dev.mb_labs.agrume.model.resource.Space;

public record SpaceDTO(int id,
                       int numeroSalle,
                       String batiment,
                       int capacite,
                       String TYPE_SALLE,
                       int etage) {

    public static SpaceDTO from(Space space){
        return new SpaceDTO(space.getId(),
                space.getNumber(),
                space.getBuilding().getCode(),
                space.getCapacity(),
                space.getTypeSalle().name(),
                space.getFloor());
    }
}
