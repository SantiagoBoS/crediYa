package com.crediya.users.domain.service;

import com.crediya.users.domain.model.User;
import com.crediya.users.domain.repository.UsersRepository;
import com.crediya.users.exception.UserAlreadyExistsException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
    private final UsersRepository usersRepository;

    public Mono<User> registerUser(User user) {
        log.info("Intentando registrar usuario con email: {}", user.getEmail());
        return usersRepository.findByEmail(user.getEmail())
            .flatMap(existing -> {
                log.warn("El usuario ya existe: {}", user.getEmail());
                return Mono.<User>error(new UserAlreadyExistsException("El correo electrónico ya está registrado"));
            })
            .switchIfEmpty(usersRepository.save(user))
                .cast(User.class)
                .doOnNext(saved -> log.info("Usuario registrado exitosamente: {}", saved.getEmail()));
    }

    public Flux<User> getAllUsers() {
        log.info("Petición GET /api/v1/usuarios recibida");
        return usersRepository.findAll()
                .doOnComplete(() -> log.info("Todos los usuarios fueron enviados al cliente"));
    }
}
