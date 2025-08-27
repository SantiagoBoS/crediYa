package com.crediya.users;

import com.crediya.users.domain.model.User;
import com.crediya.users.domain.repository.UsersRepository;
import com.crediya.users.domain.service.UserService;
import com.crediya.users.exception.UserAlreadyExistsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class UserServiceTest {
    private UsersRepository usersRepository;
    private UserService userService;

    @BeforeEach
    void setUp() {
        usersRepository = Mockito.mock(UsersRepository.class);
        userService = new UserService(usersRepository);
    }

    @Test
    void registerUser_success() {
        User user = new User(null, "Santiago", "Borrero", LocalDate.parse("1990-01-01"),
                "Calle 123", "3001234567", "santiago@example.com", 5000000.0);

        when(usersRepository.findByEmail(user.getEmail())).thenReturn(Mono.empty());
        when(usersRepository.save(any(User.class))).thenReturn(Mono.just(user));

        StepVerifier.create(userService.registerUser(user))
                .expectNext(user)
                .verifyComplete();

        verify(usersRepository, times(1)).findByEmail(user.getEmail());
        verify(usersRepository, times(1)).save(user);
    }

    @Test
    void registerUser_emailAlreadyExists() {
        User user = new User(null, "Santiago", "Borrero", LocalDate.parse("1990-01-01"),
                "Calle 123", "3001234567", "santiago@example.com", 5000000.0);

        when(usersRepository.findByEmail(user.getEmail())).thenReturn(Mono.just(user));

        StepVerifier.create(userService.registerUser(user))
                .expectErrorSatisfies(ex -> {
                    assert ex instanceof UserAlreadyExistsException;
                    assert ex.getMessage().equals("El correo electrónico ya está registrado");
                })
                .verify();

        verify(usersRepository, times(1)).findByEmail(user.getEmail());
        verify(usersRepository, never()).save(any(User.class));
    }
}