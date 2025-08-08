package com.gms.workoutservice.Exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex, HttpServletRequest request) {

        HttpStatus status = HttpStatus.NOT_FOUND;
        log.warn("Resource not found: {}", ex.getMessage());
        return new ResponseEntity<>(
            new ErrorResponse(ex.getMessage(), status.getReasonPhrase(), LocalDateTime.now(), status.value(), request.getRequestURI()),
            status
        );
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErrorResponse> handleDuplicate(DuplicateResourceException ex, HttpServletRequest request) {

    	HttpStatus status = HttpStatus.CONFLICT;
        log.warn("Duplicate resource error: {}", ex.getMessage());
        return new ResponseEntity<>(
            new ErrorResponse(ex.getMessage(), status.getReasonPhrase(), LocalDateTime.now(), status.value(), request.getRequestURI()),
            status
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request) {

        String errorMessage = ex.getBindingResult().getFieldErrors().stream()
                .map(field -> field.getField() + ": " + field.getDefaultMessage())
                .findFirst().orElse("Validation failed");

        HttpStatus status = HttpStatus.BAD_REQUEST;
        log.warn("Validation error: {}", errorMessage);
        return new ResponseEntity<>(
            new ErrorResponse(errorMessage, status.getReasonPhrase(), LocalDateTime.now(), status.value(), request.getRequestURI()),
            status
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        log.error("Unexpected error occurred: {}", ex.getMessage());
        return new ResponseEntity<>(
            new ErrorResponse("Internal server error", status.getReasonPhrase(), LocalDateTime.now(), status.value(), request.getRequestURI()),
            status
        );
    }
}
 