package dev.mb_labs.agrume.exception.user;

public class UserDoesNotExistException extends RuntimeException {

    Integer id;

    public UserDoesNotExistException(Integer id) {
        super("l'utilisateur: "+id+" n'existe pas");
        this.id = id;
    }

    public UserDoesNotExistException(Integer id, String message) {
        super(message);
        this.id = id;
    }

}
