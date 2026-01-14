package dev.mb_labs.agrume.dto.user.from;

import dev.mb_labs.agrume.model.user.User;

public record UtilisateurDTO(Integer id, String prenom, String nom, String mail) {

    public static UtilisateurDTO from(User user){
        Integer id;
        String prenom, nom, mail;
        id = user.getId();
        prenom = user.getPrenom();
        nom = user.getNom();
        mail = user.getMail();
        return new UtilisateurDTO(id,prenom,nom,mail);
    }
}
