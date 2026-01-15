package dev.mb_labs.agrume.common.exception.auth;

public class EMailAlreadyUsedException extends RuntimeException {

    String email;

    public EMailAlreadyUsedException(String email){
        super("The E-mail address \"" + email + "\" is already used.");
        this.email = email;
    }
}
