package dev.mb_labs.agrume.dto.resource.to;

import dev.mb_labs.agrume.model.resource.Room;

public record RoomDTO(String id,
                      int numeroSalle,
                      String batiment,
                      int capacite,
                      String TYPE_SALLE,
                      int etage) {

    public static RoomDTO from(Room room){
        return new RoomDTO(room.getId(),
                room.getNumeroSalle(),
                room.getBatiment().getCodeBatiment(),
                room.getCapacite(),
                room.getTypeSalle().name(),
                room.getEtage());
    }
}
