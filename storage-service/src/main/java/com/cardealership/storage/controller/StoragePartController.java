package com.cardealership.storage.controller;

import lombok.RequiredArgsConstructor;
import com.cardealership.storage.dto.StoragePartCreateRequestDto;
import com.cardealership.storage.dto.StoragePartResponseDto;
import com.cardealership.storage.service.StoragePartService;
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
@RequestMapping("/api/storage/parts")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
public class StoragePartController {

    private final StoragePartService service;

    @GetMapping
    public List<StoragePartResponseDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public StoragePartResponseDto getById(@PathVariable UUID id) {
        return service.getById(id);
    }

    @PostMapping
    public StoragePartResponseDto create(@RequestBody StoragePartCreateRequestDto request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public StoragePartResponseDto update(@PathVariable UUID id, @RequestBody StoragePartCreateRequestDto request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}
