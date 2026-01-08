package fr.ico.gestico.Exception;

public class UtilisateurNonTrouveeException extends RuntimeException {

    String mail;
    Integer id;
    String prenom;
    String nom;

    public UtilisateurNonTrouveeException(String mail){
        super("L'utilisateur :"+mail+" est introuvable");
        this.mail = mail;

    }

}
