package com.cardealership.persistence.service;

import lombok.RequiredArgsConstructor;
import com.cardealership.domain.user.UserRole;
import com.cardealership.dto.UserCreateRequestDto;
import com.cardealership.dto.UserResponseDto;
import com.cardealership.mapper.UserMapper;
import com.cardealership.persistence.entity.UserEntity;
import com.cardealership.persistence.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserDbService {

    private final UserRepository repository;
    private final UserMapper mapper;

    public List<UserResponseDto> getAllUsers() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public List<UserResponseDto> getUsersByRole(String role) {
        return repository.findByRole(UserRole.valueOf(role))
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public UserResponseDto createUser(UserCreateRequestDto request) {
        UserEntity entity = mapper.toEntity(request);
        UserEntity saved = repository.save(entity);
        return mapper.toDto(saved);
    }
}