package com.crediya.autenticacion.api;

import com.crediya.autenticacion.api.dto.mapper.UserRequestMapper;
import com.crediya.autenticacion.api.dto.mapper.UserResponseMapper;
import com.crediya.autenticacion.api.dto.request.UserRegistrationRequest;
import com.crediya.autenticacion.api.validator.RequestValidator;
import com.crediya.autenticacion.usecase.user.UserUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class Handler {

    private final UserUseCase userUseCase;
    private final RequestValidator requestValidator;
    private final UserRequestMapper userRequestMapper;
    private final UserResponseMapper userResponseMapper;

    public Mono<ServerResponse> registerUser(ServerRequest serverRequest) {
        log.info("Iniciando proceso de registro de usuario");
        
        return serverRequest.bodyToMono(UserRegistrationRequest.class)
                .flatMap(requestValidator::validateUserRegistrationRequest)
                .map(userRequestMapper::toUser)
                .map(userUseCase::registerUser)
                .map(userResponseMapper::toUserRegistrationResponse)
                .flatMap(response -> ServerResponse.status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(response))
                .doOnSuccess(response -> log.info("Usuario registrado exitosamente"))
                .doOnError(error -> log.error("Error en el proceso de registro", error));
    }
}
