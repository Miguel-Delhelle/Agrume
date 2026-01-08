package fr.ico.gestico.Dto.Buildings.Campus.ToWorld;

import fr.ico.gestico.Dto.Buildings.Batiments.ToWorld.BatimentDTO;
import fr.ico.gestico.Models.Buildings.Batiment;
import fr.ico.gestico.Models.Buildings.Campus;

import java.util.List;

public record CampusDTO(String nomCampus,
                        String nomVille,
                        List<BatimentDTO> batimentDTOList) {
    public static CampusDTO from(Campus campus){

        List<BatimentDTO> batimentDTOS =
                campus.getBatiments()
                        .stream()
                        .map(BatimentDTO::from)
                        .toList();

        return new CampusDTO(
                campus.getNomCampus(),
                campus.getVille(),
                batimentDTOS
                );
    }
}
