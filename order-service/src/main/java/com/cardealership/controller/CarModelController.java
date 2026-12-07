package com.cardealership.controller;

import lombok.RequiredArgsConstructor;
import com.cardealership.dto.CarModelCreateRequestDto;
import com.cardealership.dto.CarModelResponseDto;
import com.cardealership.persistence.service.CarModelDbService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/db/models")
@RequiredArgsConstructor
public class CarModelController {

    private final CarModelDbService service;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public List<CarModelResponseDto> getAllModels() {
        return service.getAllModels();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public CarModelResponseDto create(@RequestBody CarModelCreateRequestDto request) {
        return service.createModel(request);
    }
}