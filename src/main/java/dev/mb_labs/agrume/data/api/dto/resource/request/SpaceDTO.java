package dev.mb_labs.agrume.data.api.dto.resource.request;

import dev.mb_labs.agrume.domain.model.resource.Space;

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
