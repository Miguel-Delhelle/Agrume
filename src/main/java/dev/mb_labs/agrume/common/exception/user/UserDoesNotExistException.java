package dev.mb_labs.agrume.common.exception.user;

public class UserDoesNotExistException extends RuntimeException {

    Integer id;

    public UserDoesNotExistException(Integer id) {
        super("User id = " + id + " does not exist.");
        this.id = id;
    }

    public UserDoesNotExistException(Integer id, String message) {
        super(message);
        this.id = id;
    }

}
