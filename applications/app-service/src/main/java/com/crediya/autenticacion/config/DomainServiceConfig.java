package com.crediya.autenticacion.config;

import com.crediya.autenticacion.model.user.service.UserValidationService;
import com.crediya.autenticacion.model.user.service.impl.UserValidationServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainServiceConfig {

    @Bean
    public UserValidationService userValidationService() {
        return new UserValidationServiceImpl();
    }
}