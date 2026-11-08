package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.UserCreateRequestDto;
import org.example.dto.UserResponseDto;
import org.example.persistence.service.UserDbService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/db/users")
@RequiredArgsConstructor
public class UserController {

    private final UserDbService service;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserResponseDto> getUsers(
            @RequestParam(required = false) String role
    ) {
        if (role != null && !role.isBlank()) {
            return service.getUsersByRole(role);
        }
        return service.getAllUsers();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponseDto create(@RequestBody UserCreateRequestDto request) {
        return service.createUser(request);
    }
}