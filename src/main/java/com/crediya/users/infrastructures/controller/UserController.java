package com.crediya.users.infrastructures.controller;

import com.crediya.users.application.useCase.RegisterUserUseCase;
import com.crediya.users.domain.model.User;
import com.crediya.users.infrastructures.dto.UserRequestDTO;
import com.crediya.users.infrastructures.dto.UserResponseDTO;
import com.crediya.users.infrastructures.mapper.UserMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
public class UserController {
    private final RegisterUserUseCase registerUserUseCase;

    //Registro de un nuevo usuario y sus respectivas validaciones
    @Operation(
        summary = "Registrar un nuevo usuario",
        description = "Crea un usuario en la base de datos. Valida que el email no esté registrado previamente."
    )
    //Posibles respuestas con codigo HTTP
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Usuario creado exitosamente",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Error de validación en los campos", content = @Content),
        @ApiResponse(responseCode = "409", description = "El correo electrónico ya está registrado", content = @Content),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO userRequestDTO) {
        log.info("Recibida solicitud de registro para: {}", userRequestDTO.getEmail());
        User userDomain = UserMapper.toDomain(userRequestDTO);
        return registerUserUseCase.register(userDomain)
            .doOnNext(u -> log.info("Registro completado para: {}", u.getEmail()))
            .map(UserMapper::toDTO);
    }

    //Consulta de todos los usuarios
    @GetMapping
    public Flux<UserResponseDTO> getAllUsers() {
        log.info("Consultando todos los usuarios...");
        return registerUserUseCase.getAllUsers()
            .doOnNext(user -> log.info(
                "Usuario encontrado: {} {}",
                user.getName() + " " + user.getLastName(),
                user.getEmail()
            ))
            .doOnComplete(() -> log.info("Consulta de todos los usuarios completada"))
            .doOnError(error -> log.error("Ocurrió un error al obtener usuarios", error))
            .map(UserMapper::toDTO);
    }
}
