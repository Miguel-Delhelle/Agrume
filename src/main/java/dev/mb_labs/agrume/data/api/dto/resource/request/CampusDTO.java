package dev.mb_labs.agrume.data.api.dto.resource.request;

import dev.mb_labs.agrume.domain.model.resource.Campus;

import java.util.List;

public record CampusDTO(String nomCampus,
                        String nomVille,
                        List<BuildingDTO> buildingDTOList) {
    public static CampusDTO from(Campus campus){

        List<BuildingDTO> buildingDTOS =
                campus.getBuildings()
                        .stream()
                        .map(BuildingDTO::from)
                        .toList();

        return new CampusDTO(
                campus.getName(),
                campus.getCity(),
                buildingDTOS
                );
    }
}
