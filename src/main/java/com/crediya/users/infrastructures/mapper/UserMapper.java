package com.crediya.users.infrastructures.mapper;

import com.crediya.users.domain.model.User;
import com.crediya.users.infrastructures.dto.UserRequestDTO;
import com.crediya.users.infrastructures.dto.UserResponseDTO;
import com.crediya.users.infrastructures.entity.UserEntity;

public class UserMapper {

    //Para crear el usuario
    public static User toDomain(UserRequestDTO dto) {
        return new User(
            null,
            dto.getName(),
            dto.getLastName(),
            dto.getBirthDate(),
            dto.getAddress(),
            dto.getPhone(),
            dto.getEmail(),
            dto.getBaseSalary()
        );
    }

    //Pasa de UserEntity (DB) a un objeto de tipo User
    public static User toDomain(UserEntity entity) {
        return new User(
            entity.getId(),
            entity.getName(),
            entity.getLastName(),
            entity.getBirthDate(),
            entity.getAddress(),
            entity.getPhone(),
            entity.getEmail(),
            entity.getBaseSalary()
        );
    }

    //Pasa de objeto de tipo User a un UserEntity (DB)
    public static UserEntity toEntity(User user) {
        UserEntity entity = new UserEntity();
        entity.setId(user.getId());
        entity.setName(user.getName());
        entity.setLastName(user.getLastName());
        entity.setBirthDate(user.getBirthDate());
        entity.setAddress(user.getAddress());
        entity.setPhone(user.getPhone());
        entity.setEmail(user.getEmail());
        entity.setBaseSalary(user.getBaseSalary());
        return entity;
    }

    //Con el fin de validar el objeto de salida DTO
    public static UserResponseDTO toDTO(User user) {
        return new UserResponseDTO(
            user.getId(),
            user.getName(),
            user.getLastName(),
            user.getBirthDate(),
            user.getAddress(),
            user.getPhone(),
            user.getEmail(),
            user.getBaseSalary()
        );
    }
}
