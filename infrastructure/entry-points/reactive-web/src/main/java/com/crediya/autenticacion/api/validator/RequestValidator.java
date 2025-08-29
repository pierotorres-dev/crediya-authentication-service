package com.crediya.autenticacion.api.validator;

import com.crediya.autenticacion.api.dto.request.UserRegistrationRequest;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class RequestValidator {

    public Mono<UserRegistrationRequest> validateUserRegistrationRequest(UserRegistrationRequest request) {
        if (request == null) {
            return Mono.error(new IllegalArgumentException("El cuerpo de la petición es requerido"));
        }
        
        return Mono.just(request);
    }
}