package fr.ico.gestico.Controllers;

import fr.ico.gestico.Exception.MailDejaUtiliseException;
import fr.ico.gestico.Exception.UtilisateurNexistePasException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MailDejaUtiliseException.class)
    public ResponseEntity<ProblemDetail> handleMailDejaUtilise(
            MailDejaUtiliseException ex
    ) {
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.CONFLICT);
        problem.setTitle("Conflit de données");
        problem.setDetail(ex.getMessage());
        problem.setProperty("resource", "Utilisateur");
        problem.setProperty("field", "mail");

        return ResponseEntity.status(HttpStatus.CONFLICT).body(problem);
    }

    @ExceptionHandler(UtilisateurNexistePasException.class)
    public ResponseEntity<ProblemDetail> handleUtilisateurNotFound(
            UtilisateurNexistePasException ex
    ) {
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        problem.setTitle("Ressource introuvable");
        problem.setDetail(ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problem);
    }
}
