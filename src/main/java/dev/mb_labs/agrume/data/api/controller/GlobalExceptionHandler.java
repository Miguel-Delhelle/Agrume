package dev.mb_labs.agrume.data.api.controller;

import dev.mb_labs.agrume.common.exception.auth.EMailAlreadyUsedException;
import dev.mb_labs.agrume.common.exception.user.UserDoesNotExistException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EMailAlreadyUsedException.class)
    public ResponseEntity<ProblemDetail> handleMailDejaUtilise(
            EMailAlreadyUsedException ex
    ) {
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.CONFLICT);
        problem.setTitle("Conflit de données");
        problem.setDetail(ex.getMessage());
        problem.setProperty("resource", "Utilisateur");
        problem.setProperty("field", "mail");

        return ResponseEntity.status(HttpStatus.CONFLICT).body(problem);
    }

    @ExceptionHandler(UserDoesNotExistException.class)
    public ResponseEntity<ProblemDetail> handleUtilisateurNotFound(
            UserDoesNotExistException ex
    ) {
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        problem.setTitle("Ressource introuvable");
        problem.setDetail(ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problem);
    }
}
