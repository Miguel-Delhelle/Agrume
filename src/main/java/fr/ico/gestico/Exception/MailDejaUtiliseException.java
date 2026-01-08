package fr.ico.gestico.Exception;

public class MailDejaUtiliseException extends RuntimeException {

    String mail;

    public MailDejaUtiliseException(String mail){
        super("L'adresse mail: "+mail+" est déjà utilisée");
        this.mail = mail;
    }
}
