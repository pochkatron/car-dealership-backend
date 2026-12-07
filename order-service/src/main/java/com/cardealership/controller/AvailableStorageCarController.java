package com.cardealership.controller;

import lombok.RequiredArgsConstructor;
import com.cardealership.dto.AvailableStorageCarResponseDto;
import com.cardealership.grpc.StorageCarGrpcClient;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/cars")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('USER', 'MANAGER', 'ADMIN')")
public class AvailableStorageCarController {

    private final StorageCarGrpcClient storageCarGrpcClient;

    @GetMapping
    public List<AvailableStorageCarResponseDto> getAvailableCars() {
        return storageCarGrpcClient.getAvailableCars();
    }

    @GetMapping("/{id}")
    public AvailableStorageCarResponseDto getAvailableCarById(@PathVariable UUID id) {
        return storageCarGrpcClient.getAvailableCarById(id);
    }
}
