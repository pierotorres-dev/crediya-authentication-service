package com.crediya.autenticacion.api.exception;

import com.crediya.autenticacion.api.dto.response.ErrorResponse;
import com.crediya.autenticacion.model.user.exception.UserAlreadyExistsException;
import com.crediya.autenticacion.model.user.exception.UserValidationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(UserValidationException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleUserValidationException(UserValidationException ex) {
        log.warn("Error de validación de usuario: {}", ex.getMessage());
        
        ErrorResponse errorResponse = ErrorResponse.builder()
                .mensaje(ex.getMessage())
                .codigo("VALIDATION_ERROR")
                .timestamp(LocalDateTime.now().toString())
                .build();
                
        return Mono.just(ResponseEntity.badRequest().body(errorResponse));
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleUserAlreadyExistsException(UserAlreadyExistsException ex) {
        log.warn("Error de usuario duplicado: {}", ex.getMessage());
        
        ErrorResponse errorResponse = ErrorResponse.builder()
                .mensaje(ex.getMessage())
                .codigo("USER_ALREADY_EXISTS")
                .timestamp(LocalDateTime.now().toString())
                .build();
                
        return Mono.just(ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse));
    }

    @ExceptionHandler(Exception.class)
    public Mono<ResponseEntity<ErrorResponse>> handleGenericException(Exception ex) {
        log.error("Error interno del servidor", ex);
        
        ErrorResponse errorResponse = ErrorResponse.builder()
                .mensaje("Ha ocurrido un error interno del servidor")
                .codigo("INTERNAL_SERVER_ERROR")
                .timestamp(LocalDateTime.now().toString())
                .build();
                
        return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse));
    }
}