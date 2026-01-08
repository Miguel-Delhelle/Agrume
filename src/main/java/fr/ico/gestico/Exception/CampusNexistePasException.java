package fr.ico.gestico.Exception;

public class CampusNexistePasException extends RuntimeException {

    String nom;

    public CampusNexistePasException(String nom) {
        super("Le campus: "+nom+" n'existe pas");
    }
}
