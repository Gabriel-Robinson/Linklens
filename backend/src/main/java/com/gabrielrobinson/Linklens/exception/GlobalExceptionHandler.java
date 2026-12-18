package com.gabrielrobinson.Linklens.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handles requests for URLs that do not exist
    @ExceptionHandler(UrlNotFoundException.class)
    public ResponseEntity<String> handleUrlNotFound(
            UrlNotFoundException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ex.getMessage());
    }

    // Handles requests for expired URLs
    @ExceptionHandler(UrlExpiredException.class)
    public ResponseEntity<String> handleUrlExpired(
            UrlExpiredException ex) {

        return ResponseEntity.status(HttpStatus.GONE)
                .body(ex.getMessage());
    }
}