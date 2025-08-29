package com.crediya.autenticacion.jpa.helper;

import com.crediya.autenticacion.jpa.JPARepository;
import com.crediya.autenticacion.jpa.JPARepositoryAdapter;
import com.crediya.autenticacion.jpa.entity.UserEntity;
import com.crediya.autenticacion.model.user.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.reactivecommons.utils.ObjectMapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class AdapterOperationsTest {

    @Mock
    private JPARepository repository;

    @Mock
    private ObjectMapper objectMapper;

    private JPARepositoryAdapter adapter;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        adapter = new JPARepositoryAdapter(repository, objectMapper);
    }

    @Test
    void testSave() {
        // Given
        User user = User.builder()
                .nombre("Test")
                .apellido("User")
                .email("test@test.com")
                .salarioBase(new BigDecimal("1000000"))
                .build();
        
        UserEntity userEntity = UserEntity.builder()
                .nombre("Test")
                .apellido("User")
                .email("test@test.com")
                .salarioBase(new BigDecimal("1000000"))
                .idUsuario(1L)
                .build();

        when(objectMapper.map(user, UserEntity.class)).thenReturn(userEntity);
        when(repository.save(userEntity)).thenReturn(userEntity);
        when(objectMapper.map(userEntity, User.class)).thenReturn(user.toBuilder().idUsuario(1L).build());

        // When
        User result = adapter.saveUser(user);

        // Then
        assertEquals("Test", result.getNombre());
        assertEquals("test@test.com", result.getEmail());
        assertEquals(1L, result.getIdUsuario());
    }

    @Test
    void testExistsByEmail() {
        // Given
        String email = "test@test.com";
        when(repository.existsByEmail(email)).thenReturn(true);

        // When
        boolean result = adapter.existsByEmail(email);

        // Then
        assertEquals(true, result);
    }

    @Test
    void testGetUserByEmail() {
        // Given
        String email = "test@test.com";
        UserEntity userEntity = UserEntity.builder()
                .nombre("Test")
                .apellido("User")
                .email(email)
                .salarioBase(new BigDecimal("1000000"))
                .idUsuario(1L)
                .build();
        
        User expectedUser = User.builder()
                .nombre("Test")
                .apellido("User")
                .email(email)
                .salarioBase(new BigDecimal("1000000"))
                .idUsuario(1L)
                .build();

        when(repository.findByEmail(email)).thenReturn(userEntity);
        when(objectMapper.map(userEntity, User.class)).thenReturn(expectedUser);

        // When
        Optional<User> result = adapter.getUserByEmail(email);

        // Then
        assertEquals(true, result.isPresent());
        assertEquals(email, result.get().getEmail());
    }

    @Test
    void testGetAllUsers() {
        // Given
        UserEntity userEntity = UserEntity.builder()
                .nombre("Test")
                .apellido("User")
                .email("test@test.com")
                .salarioBase(new BigDecimal("1000000"))
                .idUsuario(1L)
                .build();
        
        User expectedUser = User.builder()
                .nombre("Test")
                .apellido("User")
                .email("test@test.com")
                .salarioBase(new BigDecimal("1000000"))
                .idUsuario(1L)
                .build();

        when(repository.findAll()).thenReturn(List.of(userEntity));
        when(objectMapper.map(userEntity, User.class)).thenReturn(expectedUser);

        // When
        List<User> result = adapter.getAllUsers();

        // Then
        assertEquals(1, result.size());
        assertEquals("test@test.com", result.get(0).getEmail());
    }
}
