package com.cardealership.storage.controller;

import lombok.RequiredArgsConstructor;
import com.cardealership.storage.dto.StorageCarCreateRequestDto;
import com.cardealership.storage.dto.StorageCarResponseDto;
import com.cardealership.storage.service.StorageCarService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/storage/cars")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
public class StorageCarController {

    private final StorageCarService service;

    @GetMapping
    public List<StorageCarResponseDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public StorageCarResponseDto getById(@PathVariable UUID id) {
        return service.getById(id);
    }

    @PostMapping
    public StorageCarResponseDto create(@RequestBody StorageCarCreateRequestDto request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public StorageCarResponseDto update(@PathVariable UUID id, @RequestBody StorageCarCreateRequestDto request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}
