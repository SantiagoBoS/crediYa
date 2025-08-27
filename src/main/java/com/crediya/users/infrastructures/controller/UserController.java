package com.crediya.users.infrastructures.controller;

import com.crediya.users.application.useCase.RegisterUserUseCase;
import com.crediya.users.domain.model.User;
import com.crediya.users.infrastructures.dto.UserRequestDTO;
import com.crediya.users.infrastructures.dto.UserResponseDTO;
import com.crediya.users.infrastructures.mapper.UserMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;

@Slf4j
@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
public class UserController {
    private final RegisterUserUseCase registerUserUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO userRequestDTO) {
        log.info("Recibida solicitud de registro para: {}", userRequestDTO.getEmail());
        User userDomain = UserMapper.toDomain(userRequestDTO);
        return registerUserUseCase.register(userDomain)
                .doOnNext(u -> log.info("Registro completado para: {}", u.getEmail()))
                .map(UserMapper::toDTO);
    }

    @GetMapping
    public Flux<UserResponseDTO> getAllUsers() {
        log.info("Consultando todos los usuarios...");
        return registerUserUseCase.getAllUsers()
                .doOnNext(user -> log.info(
                        "Usuario encontrado: {} {}",
                        user.getName() + " " + user.getLastName(),
                        user.getBirthDate(),
                        user.getAddress(),
                        user.getEmail(),
                        user.getPhone(),
                        user.getBaseSalary()
                ))
                .doOnComplete(() -> log.info("Consulta de todos los usuarios completada"))
                .doOnError(error -> log.error("Ocurrió un error al obtener usuarios", error))
                .map(UserMapper::toDTO);
    }
}
