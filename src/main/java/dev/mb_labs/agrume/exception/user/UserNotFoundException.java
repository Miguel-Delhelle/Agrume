package dev.mb_labs.agrume.exception.user;

public class UserNotFoundException extends RuntimeException {

    String mail;
    Integer id;
    String prenom;
    String nom;

    public UserNotFoundException(String mail){
        super("L'utilisateur :"+mail+" est introuvable");
        this.mail = mail;

    }

}
