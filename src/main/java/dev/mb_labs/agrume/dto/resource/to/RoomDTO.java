package dev.mb_labs.agrume.dto.resource.to;

import dev.mb_labs.agrume.model.resource.Space;

public record RoomDTO(String id,
                      int numeroSalle,
                      String batiment,
                      int capacite,
                      String TYPE_SALLE,
                      int etage) {

    public static RoomDTO from(Space space){
        return new RoomDTO(space.getId(),
                space.getNumber(),
                space.getBuilding().getCode(),
                space.getCapacity(),
                space.getTypeSalle().name(),
                space.getFloor());
    }
}
