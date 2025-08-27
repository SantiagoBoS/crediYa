package com.crediya.users.infrastructures.repository;

import com.crediya.users.domain.model.User;
import com.crediya.users.domain.repository.UsersRepository;
import com.crediya.users.infrastructures.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class UsersRepositoryAdapter implements UsersRepository {
    private final SpringDataUsersRepository springDataUsersRepository;

    @Override
    public Mono<User> save(User user) {
        return springDataUsersRepository.save(UserMapper.toEntity(user))
                .map(UserMapper::toDomain);
    }

    @Override
    public Mono<User> findByEmail(String email) {
        return springDataUsersRepository.findByEmail(email)
                .map(UserMapper::toDomain);
    }

    @Override
    public Flux<User> findAll() {
        return springDataUsersRepository.findAll()
                .map(UserMapper::toDomain);
    }
}
