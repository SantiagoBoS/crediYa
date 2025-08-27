package com.crediya.users.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // Manejo de validaciones para @Valid
    @ExceptionHandler(WebExchangeBindException.class)
    public Mono<Map<String, Object>> handleValidationExceptions(WebExchangeBindException ex) {
        Map<String, String> fieldErrors = new HashMap<>();
        ex.getFieldErrors().forEach(error -> fieldErrors.put(error.getField(), error.getDefaultMessage()));

        Map<String, Object> response = new HashMap<>();
        response.put("Status", 400);
        response.put("Error", "Validacion fallida");
        response.put("Details", fieldErrors);

        return Mono.just(response);
    }

    // Manejo de usuario ya existente
    @ExceptionHandler(UserAlreadyExistsException.class)
    public Mono<ResponseEntity<Map<String, Object>>> handleUserExists(UserAlreadyExistsException ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("Error", ex.getMessage());
        return Mono.just(ResponseEntity.status(HttpStatus.CONFLICT).body(error));
    }

    // Manejo de errores genéricos
    @ExceptionHandler(Exception.class)
    public Mono<ResponseEntity<Map<String, Object>>> handleGeneric(Exception ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("error", "Ocurrió un error en el servidor");
        error.put("details", ex.getMessage());
        return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error));
    }
}
