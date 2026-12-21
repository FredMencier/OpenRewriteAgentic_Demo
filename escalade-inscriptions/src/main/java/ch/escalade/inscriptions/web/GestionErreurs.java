package ch.escalade.inscriptions.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import ch.escalade.inscriptions.service.InscriptionRefuseeException;
import ch.escalade.inscriptions.service.RessourceIntrouvableException;
import ch.escalade.inscriptions.web.dto.ErreurDto;

@RestControllerAdvice
public class GestionErreurs {

    @ExceptionHandler(RessourceIntrouvableException.class)
    public ResponseEntity<ErreurDto> introuvable(RessourceIntrouvableException e) {
        return new ResponseEntity<ErreurDto>(new ErreurDto(404, e.getMessage()), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InscriptionRefuseeException.class)
    public ResponseEntity<ErreurDto> refusee(InscriptionRefuseeException e) {
        return new ResponseEntity<ErreurDto>(new ErreurDto(409, e.getMessage()), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErreurDto> invalide(MethodArgumentNotValidException e) {
        ErreurDto erreur = new ErreurDto(400, "Requete invalide");
        for (FieldError fe : e.getBindingResult().getFieldErrors()) {
            erreur.getDetails().add(fe.getField() + " : " + fe.getDefaultMessage());
        }
        return new ResponseEntity<ErreurDto>(erreur, HttpStatus.BAD_REQUEST);
    }
}
