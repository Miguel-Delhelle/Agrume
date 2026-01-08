package fr.ico.gestico.Dto.Buildings.Batiments.ToWorld;

import fr.ico.gestico.Dto.Buildings.Salle.ToWorld.SalleDTO;
import fr.ico.gestico.Models.Buildings.Batiment;
import fr.ico.gestico.Models.Buildings.Salle;

import java.util.List;

public record BatimentDTO(String codeBatiment,
                          int anneeConstruction,
                          String nomCampus,
                          List<SalleDTO> salleList) {
    public static BatimentDTO from(Batiment batiment){

        List<SalleDTO> dtoList = batiment
                .getSalles()
                .stream()
                .map(SalleDTO::from)
                .toList();

        return new BatimentDTO(
                batiment.getCodeBatiment(),
                batiment.getAnneeConstruction(),
                batiment.getCampusParent().getNomCampus(),
                dtoList
        );
    }
}



