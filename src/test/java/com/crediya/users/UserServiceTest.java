package com.crediya.users;

import com.crediya.users.domain.model.User;
import com.crediya.users.domain.repository.UsersRepository;
import com.crediya.users.domain.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserServiceTest {

    @Mock
    private UsersRepository usersRepository;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User(
            null,
            "Santiago",
            "Pérez",
            LocalDate.parse("1990-01-01"),
            "Calle 123",
            "3001234567",
            "santiago@test.com",
            2500.0
        );
    }

    @Test
    void testRegisterUser_NewUser_Success() {
        // Simulamos que no existe el usuario
        when(usersRepository.findByEmail(user.getEmail())).thenReturn(Mono.empty());
        // Simulamos que se guarda bien
        when(usersRepository.save(user)).thenReturn(Mono.just(user));

        Mono<User> result = userService.registerUser(user);

        User saved = result.block();
        assertNotNull(saved);
        assertEquals("santiago@test.com", saved.getEmail());
        verify(usersRepository, times(1)).save(user);
    }
}