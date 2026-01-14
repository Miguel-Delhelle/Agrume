package dev.mb_labs.agrume.dto.resource.to;

import dev.mb_labs.agrume.model.resource.Building;

import java.util.List;

public record BuildingDTO(String codeBatiment,
                          int anneeConstruction,
                          String nomCampus,
                          List<RoomDTO> salleList) {
    public static BuildingDTO from(Building building){

        List<RoomDTO> dtoList = building
                .getSpaces()
                .stream()
                .map(RoomDTO::from)
                .toList();

        return new BuildingDTO(
                building.getCode(),
                building.getYearOfConstruction(),
                building.getCampus().getName(),
                dtoList
        );
    }
}



