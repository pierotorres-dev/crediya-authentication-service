package com.crediya.autenticacion.jpa;

import com.crediya.autenticacion.jpa.entity.UserEntity;
import com.crediya.autenticacion.jpa.helper.AdapterOperations;
import com.crediya.autenticacion.model.user.User;
import com.crediya.autenticacion.model.user.gateways.UserRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@Slf4j
public class JPARepositoryAdapter extends AdapterOperations<User, UserEntity, Long, JPARepository>
        implements UserRepository {

    public JPARepositoryAdapter(JPARepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, User.class));
    }

    @Override
    @Transactional
    public User saveUser(User user) {
        log.debug("Guardando usuario en base de datos: {}", user.getEmail());
        try {
            UserEntity userEntity = mapper.map(user, UserEntity.class);
            UserEntity savedEntity = repository.save(userEntity);
            User savedUser = mapper.map(savedEntity, User.class);
            log.debug("Usuario guardado exitosamente con ID: {}", savedUser.getIdUsuario());
            return savedUser;
        } catch (Exception e) {
            log.error("Error al guardar usuario: {}", user.getEmail(), e);
            throw e;
        }
    }

    @Override
    public List<User> getAllUsers() {
        log.debug("Obteniendo todos los usuarios");
        return repository.findAll().stream()
                .map(entity -> mapper.map(entity, User.class))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<User> getUserByEmail(String email) {
        log.debug("Buscando usuario por email: {}", email);
        UserEntity userEntity = repository.findByEmail(email);
        if (userEntity != null) {
            return Optional.of(mapper.map(userEntity, User.class));
        }
        return Optional.empty();
    }

    @Override
    public boolean existsByEmail(String email) {
        log.debug("Verificando existencia de usuario por email: {}", email);
        return repository.existsByEmail(email);
    }
}