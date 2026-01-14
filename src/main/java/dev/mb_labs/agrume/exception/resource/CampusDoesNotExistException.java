package dev.mb_labs.agrume.exception.resource;

public class CampusDoesNotExistException extends RuntimeException {

    String nom;

    public CampusDoesNotExistException(String nom) {
        super("Le campus: "+nom+" n'existe pas");
    }
}
