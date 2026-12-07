package com.cardealership.mapper;

import com.cardealership.domain.user.UserRole;
import com.cardealership.dto.UserCreateRequestDto;
import com.cardealership.dto.UserResponseDto;
import com.cardealership.persistence.entity.UserEntity;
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