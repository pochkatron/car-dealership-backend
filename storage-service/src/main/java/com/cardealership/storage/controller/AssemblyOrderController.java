package com.cardealership.storage.controller;

import lombok.RequiredArgsConstructor;
import com.cardealership.storage.dto.AssemblyOrderCreateRequestDto;
import com.cardealership.storage.dto.AssemblyOrderResponseDto;
import com.cardealership.storage.dto.AssemblyOrderUpdateRequestDto;
import com.cardealership.storage.service.AssemblyOrderService;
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
@RequestMapping("/api/assembly-orders")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
public class AssemblyOrderController {

    private final AssemblyOrderService service;

    @GetMapping
    public List<AssemblyOrderResponseDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public AssemblyOrderResponseDto getById(@PathVariable UUID id) {
        return service.getById(id);
    }

    @PostMapping
    public AssemblyOrderResponseDto create(@RequestBody AssemblyOrderCreateRequestDto request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public AssemblyOrderResponseDto update(@PathVariable UUID id, @RequestBody AssemblyOrderUpdateRequestDto request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}
