package org.example.mapper;

import org.example.domain.user.UserRole;
import org.example.dto.UserCreateRequestDto;
import org.example.dto.UserResponseDto;
import org.example.persistence.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponseDto toDto(UserEntity entity);

    @Mapping(target = "role", expression = "java(toRole(request.getRole()))")
    UserEntity toEntity(UserCreateRequestDto request);

    default UserRole toRole(String role) {
        return UserRole.valueOf(role);
    }
}