package edu.polytech.tp_springboot_usergrouplogs.Config;


import edu.polytech.tp_springboot_usergrouplogs.DTO.MyApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Toutes les erreurs de l'API sont renvoyées dans le même format JSON :
 * { "status": "error", "message": "...", "data": null, "errors": [...] }
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // Erreurs "métier" lancées avec new ResponseStatusException(STATUS, "message")
    // (404 introuvable, 409 doublon, 401 mauvais mot de passe / token manquant...)
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<MyApiResponse<Void>> handleStatus(ResponseStatusException ex) {
        String reason = ex.getReason() != null ? ex.getReason() : "Erreur";
        return error(ex.getStatusCode(), reason);
    }

    // @Valid a échoué : un message par champ invalide
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MyApiResponse<Void>> handleValidation(MethodArgumentNotValidException ex) {
        List<String> errors = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(MyApiResponse.error("Validation failed", errors));
    }

    // Corps de la requête absent ou JSON mal formé (ex : virgule manquante)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<MyApiResponse<Void>> handleBadJson(HttpMessageNotReadableException ex) {
        return error(HttpStatus.BAD_REQUEST, "Corps de la requête absent ou JSON mal formé");
    }

    // Paramètre du mauvais type (ex : GET /users/abc alors qu'on attend un nombre)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<MyApiResponse<Void>> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        return error(HttpStatus.BAD_REQUEST, "Valeur invalide pour le paramètre '" + ex.getName() + "'");
    }

    // Route inconnue (ex : GET /userss)
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<MyApiResponse<Void>> handleNoRoute(NoResourceFoundException ex) {
        return error(HttpStatus.NOT_FOUND, "Route introuvable : /" + ex.getResourcePath());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<MyApiResponse<Void>> handleOther(Exception ex) {
        // Autres erreurs standard de Spring MVC (405 méthode non autorisée, 415 Content-Type non supporté,
        // paramètre obligatoire manquant...) : on garde leur code HTTP et leur explication.
        if (ex instanceof ErrorResponse er) {
            String detail = er.getBody().getDetail() != null ? er.getBody().getDetail() : "Requête invalide";
            return error(er.getStatusCode(), detail);
        }
        // Toute autre erreur = bug ou panne (base de données...) : on la note dans les logs du serveur,
        // mais on ne renvoie JAMAIS son message au client (il peut contenir des détails internes : SQL, etc.).
        log.error("Erreur inattendue", ex);
        return error(HttpStatus.INTERNAL_SERVER_ERROR, "Erreur interne du serveur");
    }

    private ResponseEntity<MyApiResponse<Void>> error(HttpStatusCode status, String message) {
        return ResponseEntity.status(status).body(MyApiResponse.error(message, List.of(message)));
    }
}
