package fr.ico.gestico.Exception;

public class UtilisateurNexistePasException extends RuntimeException {

    Integer id;

    public UtilisateurNexistePasException(Integer id) {
        super("l'utilisateur: "+id+" n'existe pas");
        this.id = id;
    }

    public UtilisateurNexistePasException(Integer id, String message) {
        super(message);
        this.id = id;
    }

}
