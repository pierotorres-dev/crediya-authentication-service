package com.crediya.autenticacion.usecase.user.impl;

import com.crediya.autenticacion.model.user.User;
import com.crediya.autenticacion.model.user.exception.UserAlreadyExistsException;
import com.crediya.autenticacion.model.user.gateways.UserRepository;
import com.crediya.autenticacion.model.user.service.UserValidationService;
import com.crediya.autenticacion.usecase.user.UserUseCase;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UserUseCaseImpl implements UserUseCase {
    private final UserRepository userRepository;
    private final UserValidationService userValidationService;

    @Override
    public User registerUser(User user) {
        try {
            userValidationService.validateUser(user);

            if (userRepository.existsByEmail(user.getEmail())) {
                throw new UserAlreadyExistsException(
                        "Ya existe un usuario registrado con el correo electrónico: " + user.getEmail()
                );
            }

            return userRepository.saveUser(user);

        } catch (Exception e) {
            throw e;
        }
    }
}
