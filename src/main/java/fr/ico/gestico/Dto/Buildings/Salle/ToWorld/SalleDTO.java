package fr.ico.gestico.Dto.Buildings.Salle.ToWorld;

import fr.ico.gestico.Models.Buildings.Salle;

public record SalleDTO(String id,
                       int numeroSalle,
                       String batiment,
                       int capacite,
                       String TYPE_SALLE,
                       int etage) {

    public static SalleDTO from(Salle salle){
        return new SalleDTO(salle.getId(),
                salle.getNumeroSalle(),
                salle.getBatiment().getCodeBatiment(),
                salle.getCapacite(),
                salle.getTypeSalle().name(),
                salle.getEtage());
    }
}
