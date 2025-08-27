package com.crediya.users.application.useCase;

import com.crediya.users.domain.model.User;
import com.crediya.users.domain.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class RegisterUserUseCase {

    private final UserService userService;

    public Mono<User> register(User user) {
        return userService.registerUser(user);
    }

    public Flux<User> getAllUsers() {
        return userService.getAllUsers();
    }
}

