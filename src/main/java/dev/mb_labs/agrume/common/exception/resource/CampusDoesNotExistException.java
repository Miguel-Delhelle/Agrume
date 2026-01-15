package dev.mb_labs.agrume.common.exception.resource;

public class CampusDoesNotExistException extends RuntimeException {

    public CampusDoesNotExistException(int id) {
        super("There is no Campus for which id = "+ id + ".");
    }

}
