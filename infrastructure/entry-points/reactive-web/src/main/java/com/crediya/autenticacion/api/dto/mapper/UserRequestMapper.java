package com.crediya.autenticacion.api.dto.mapper;

import com.crediya.autenticacion.api.dto.request.UserRegistrationRequest;
import com.crediya.autenticacion.model.user.User;
import org.springframework.stereotype.Component;

@Component
public class UserRequestMapper {

    public User toUser(UserRegistrationRequest request) {
        return User.builder()
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .email(request.getEmail())
                .documentoIdentidad(request.getDocumentoIdentidad())
                .telefono(request.getTelefono())
                .idRol(request.getIdRol())
                .salarioBase(request.getSalarioBase())
                .build();
    }
}
