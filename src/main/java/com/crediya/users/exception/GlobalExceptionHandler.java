package com.crediya.users.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // Manejo de validaciones @Valid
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
    public Mono<Map<String, String>> handleUserExists(UserAlreadyExistsException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("Error", ex.getMessage());
        return Mono.just(error);
    }

    // Manejo de errores genéricos
    @ExceptionHandler(Exception.class)
    public Mono<Map<String, String>> handleGeneric(Exception ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Ocurrió un error en el servidor: " + ex.getMessage());
        return Mono.just(error);
    }
}
