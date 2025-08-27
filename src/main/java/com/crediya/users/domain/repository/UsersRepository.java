package com.crediya.users.domain.repository;

import com.crediya.users.domain.model.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UsersRepository {
    Mono<User> save(User user);
    Mono<User> findByEmail(String email);
    Flux<User> findAll();
}
