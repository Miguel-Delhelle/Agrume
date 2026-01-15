package dev.mb_labs.agrume.data.api.dto.resource.request;

import dev.mb_labs.agrume.domain.model.resource.Building;

import java.util.List;

public record BuildingDTO(String codeBatiment,
                          int anneeConstruction,
                          String nomCampus,
                          List<SpaceDTO> salleList) {
    public static BuildingDTO from(Building building){

        List<SpaceDTO> dtoList = building
                .getSpaces()
                .stream()
                .map(SpaceDTO::from)
                .toList();

        return new BuildingDTO(
                building.getCode(),
                building.getYearOfConstruction(),
                building.getCampus().getName(),
                dtoList
        );
    }
}



