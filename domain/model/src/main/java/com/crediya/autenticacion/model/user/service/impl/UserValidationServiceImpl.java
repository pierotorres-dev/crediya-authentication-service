package com.crediya.autenticacion.model.user.service.impl;

import com.crediya.autenticacion.model.user.User;
import com.crediya.autenticacion.model.user.exception.UserValidationException;
import com.crediya.autenticacion.model.user.service.UserValidationService;

import java.math.BigDecimal;
import java.util.regex.Pattern;

public class UserValidationServiceImpl implements UserValidationService {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"
    );

    private static final BigDecimal MIN_SALARY = BigDecimal.ZERO;
    private static final BigDecimal MAX_SALARY = new BigDecimal("15000000");

    @Override
    public void validateUser(User user) {
        validateRequiredFields(user);
        validateEmailFormat(user.getEmail());
        validateSalary(user.getSalarioBase());
    }

    private void validateRequiredFields(User user) {
        if (isNullOrEmpty(user.getNombre())) {
            throw new UserValidationException("El nombre es obligatorio");
        }
        if (isNullOrEmpty(user.getApellido())) {
            throw new UserValidationException("El apellido es obligatorio");
        }
        if (isNullOrEmpty(user.getEmail())) {
            throw new UserValidationException("El correo electrónico es obligatorio");
        }
        if (user.getSalarioBase() == null) {
            throw new UserValidationException("El salario base es obligatorio");
        }
    }

    private void validateEmailFormat(String email) {
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new UserValidationException("El formato del correo electrónico no es válido");
        }
    }

    private void validateSalary(BigDecimal salary) {
        if (salary.compareTo(MIN_SALARY) < 0 || salary.compareTo(MAX_SALARY) > 0) {
            throw new UserValidationException("El salario base debe estar entre 0 y 15,000,000");
        }
    }

    private boolean isNullOrEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
