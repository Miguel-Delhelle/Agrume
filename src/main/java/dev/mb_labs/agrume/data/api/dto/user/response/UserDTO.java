package dev.mb_labs.agrume.data.api.dto.user.response;

import dev.mb_labs.agrume.domain.model.user.User;

public record UserDTO(Integer id, String prenom, String nom, String mail) {

    public static UserDTO from(User user){
        Integer id;
        String prenom, nom, mail;
        id = user.getId();
        prenom = user.getFirstName();
        nom = user.getLastName();
        mail = user.getEmail();
        return new UserDTO(id,prenom,nom,mail);
    }
}
