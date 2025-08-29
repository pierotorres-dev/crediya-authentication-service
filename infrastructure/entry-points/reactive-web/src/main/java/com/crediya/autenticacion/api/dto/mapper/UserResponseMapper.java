package com.crediya.autenticacion.api.dto.mapper;

import com.crediya.autenticacion.api.dto.response.UserRegistrationResponse;
import com.crediya.autenticacion.model.user.User;
import org.springframework.stereotype.Component;

@Component
public class UserResponseMapper {

    public UserRegistrationResponse toUserRegistrationResponse(User user) {
        return UserRegistrationResponse.builder()
                .idUsuario(user.getIdUsuario())
                .nombre(user.getNombre())
                .apellido(user.getApellido())
                .email(user.getEmail())
                .documentoIdentidad(user.getDocumentoIdentidad())
                .telefono(user.getTelefono())
                .idRol(user.getIdRol())
                .salarioBase(user.getSalarioBase())
                .build();
    }
}
