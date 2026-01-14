package dev.mb_labs.agrume.dto.resource.to;

import dev.mb_labs.agrume.model.resource.Campus;

import java.util.List;

public record CampusDTO(String nomCampus,
                        String nomVille,
                        List<BuildingDTO> buildingDTOList) {
    public static CampusDTO from(Campus campus){

        List<BuildingDTO> buildingDTOS =
                campus.getBatiments()
                        .stream()
                        .map(BuildingDTO::from)
                        .toList();

        return new CampusDTO(
                campus.getNomCampus(),
                campus.getVille(),
                buildingDTOS
                );
    }
}
