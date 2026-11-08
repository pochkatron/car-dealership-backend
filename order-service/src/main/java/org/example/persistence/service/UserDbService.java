package org.example.persistence.service;

import lombok.RequiredArgsConstructor;
import org.example.domain.user.UserRole;
import org.example.dto.UserCreateRequestDto;
import org.example.dto.UserResponseDto;
import org.example.mapper.UserMapper;
import org.example.persistence.entity.UserEntity;
import org.example.persistence.repository.UserRepository;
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