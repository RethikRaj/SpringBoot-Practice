package in.rethikraj.SpringBootCRUDdemo.exception;

import in.rethikraj.SpringBootCRUDdemo.dto.ExceptionResponsedto;
import in.rethikraj.SpringBootCRUDdemo.dto.ValidationExceptionResponsedto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionResponsedto> handleResourceNotFoundException(ResourceNotFoundException ex, HttpServletRequest request) {
        ExceptionResponsedto exceptionResponsedto =
                new ExceptionResponsedto(
                        LocalDateTime.now(),
                        HttpStatus.NOT_FOUND.value(),
                        HttpStatus.NOT_FOUND.getReasonPhrase(),
                        ex.getMessage(),
                        request.getRequestURI()
                );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exceptionResponsedto);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ExceptionResponsedto> handleDuplicateResourceException(DuplicateResourceException ex, HttpServletRequest request) {
        ExceptionResponsedto exceptionResponsedto =
                new ExceptionResponsedto(
                        LocalDateTime.now(),
                        HttpStatus.CONFLICT.value(),
                        HttpStatus.CONFLICT.getReasonPhrase(),
                        ex.getMessage(),
                        request.getRequestURI());

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exceptionResponsedto);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationExceptionResponsedto> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest request) {

        Map<String, String> fieldErrors = new HashMap<>();

        ex.getBindingResult().getFieldErrors()
                .forEach((error) -> fieldErrors.put(error.getField(), error.getDefaultMessage()));

        ValidationExceptionResponsedto validationExceptionResponsedto = new ValidationExceptionResponsedto(
                        LocalDateTime.now(),
                        HttpStatus.BAD_REQUEST.value(),
                        HttpStatus.BAD_REQUEST.getReasonPhrase(),
                        "Validation failed",
                        request.getRequestURI(),
                        fieldErrors
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(validationExceptionResponsedto);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExceptionResponsedto> handleRuntimeException(RuntimeException ex, HttpServletRequest request) {
        ExceptionResponsedto exceptionResponsedto =
                new ExceptionResponsedto(
                        LocalDateTime.now(),
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                        ex.getMessage(),
                        request.getRequestURI());

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(exceptionResponsedto);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponsedto> handleGenericException(Exception ex, HttpServletRequest request) {
        System.out.println("Exception " + ex);
        ExceptionResponsedto exceptionResponsedto =
                new ExceptionResponsedto(
                        LocalDateTime.now(),
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                        "Something went wrong . Please try again.",
                        request.getRequestURI());

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(exceptionResponsedto);
    }
}

