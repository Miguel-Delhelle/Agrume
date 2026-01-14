package dev.mb_labs.agrume.exception.auth;

public class EMailAlreadyUsedException extends RuntimeException {

    String mail;

    public EMailAlreadyUsedException(String mail){
        super("L'adresse mail: "+mail+" est déjà utilisée");
        this.mail = mail;
    }
}
