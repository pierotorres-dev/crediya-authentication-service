package com.crediya.autenticacion.model.user.gateways;

import com.crediya.autenticacion.model.user.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User saveUser(User user);
    List<User> getAllUsers();
    Optional<User> getUserByEmail(String email);
    boolean existsByEmail(String email);
}