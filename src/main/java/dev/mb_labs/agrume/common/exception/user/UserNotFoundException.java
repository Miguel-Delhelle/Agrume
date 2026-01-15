package dev.mb_labs.agrume.common.exception.user;

public class UserNotFoundException extends RuntimeException {

    String email;
    Integer id;
    String firstName;
    String lastName;

    public UserNotFoundException(String email){
        super("User \"" + email + "\" wasn't found.");
        this.email = email;
    }

}
