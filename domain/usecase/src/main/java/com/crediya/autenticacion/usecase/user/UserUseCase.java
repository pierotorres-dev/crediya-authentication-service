package com.crediya.autenticacion.usecase.user;

import com.crediya.autenticacion.model.user.User;

public interface UserUseCase {
    User registerUser(User user);
}