package fr.ico.gestico.Dto.Utilisateurs.ToWorld;

import fr.ico.gestico.Models.Utilisateurs.Utilisateur;

public record UtilisateurDTO(Integer id, String prenom, String nom, String mail) {

    public static UtilisateurDTO from(Utilisateur utilisateur){
        Integer id;
        String prenom, nom, mail;
        id = utilisateur.getId();
        prenom = utilisateur.getPrenom();
        nom = utilisateur.getNom();
        mail = utilisateur.getMail();
        return new UtilisateurDTO(id,prenom,nom,mail);
    }
}
