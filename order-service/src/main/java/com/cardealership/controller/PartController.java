package com.cardealership.controller;

import lombok.RequiredArgsConstructor;
import com.cardealership.dto.PartCreateRequestDto;
import com.cardealership.dto.PartResponseDto;
import com.cardealership.persistence.service.PartDbService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/db/parts")
@RequiredArgsConstructor
public class PartController {

    private final PartDbService service;

    @GetMapping
    @PreAuthorize("hasAnyRole('MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public List<PartResponseDto> getAllParts() {
        return service.getAllParts();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public PartResponseDto create(@RequestBody PartCreateRequestDto request) {
        return service.createPart(request);
    }
}