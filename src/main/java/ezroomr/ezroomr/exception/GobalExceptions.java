package ezroomr.ezroomr.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import ezroomr.ezroomr.util.Constants;

@RestControllerAdvice
public class GobalExceptions {

    // Control usuario duplicado
    @ExceptionHandler(UserExceptions.UserAlready.class)
    public ResponseEntity<ErrorResponse> handleUserAlready(UserExceptions.UserAlready ex) {
        ErrorResponse error = new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage(),
                LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    // Control usuario no encontrado
    @ExceptionHandler(UserExceptions.UserNotFound.class)
    public ResponseEntity<ErrorResponse> handleUserNotFound(UserExceptions.UserNotFound ex) {
        ErrorResponse error = new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage(),
                LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    // Control email duplicado
    @ExceptionHandler(UserExceptions.EmailAlready.class)
    public ResponseEntity<ErrorResponse> handleEmailAlready(UserExceptions.EmailAlready ex) {
        ErrorResponse error = new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage(),
                LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    // Control email no encontrado
    @ExceptionHandler(UserExceptions.EmailNotFound.class)
    public ResponseEntity<ErrorResponse> handleEmailNotFound(UserExceptions.EmailNotFound ex) {
        ErrorResponse error = new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage(),
                LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    // Control errores de validación de los campos del DTO
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(
            MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    // Control por si acaso se produce un error de integridad en la base de datos (por ejemplo,
    // email o username duplicados)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDatabaseErrors(DataIntegrityViolationException ex) {
        String message = Constants.DATABASE_INTEGRITY_ERROR;
        String exceptionMessage = ex.getMostSpecificCause().getMessage();

        if (exceptionMessage.contains("email")) {
            message = Constants.EMAIL_ALREADY_EXISTS;
        } else if (exceptionMessage.contains("username")) {
            message = Constants.USER_ALREADY_EXISTS;
        }

        ErrorResponse error =
                new ErrorResponse(HttpStatus.CONFLICT.value(), message, LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    // Control cualquier excepcion no controlada
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        ErrorResponse error = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                Constants.INTERNAL_SERVER_ERROR, LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
