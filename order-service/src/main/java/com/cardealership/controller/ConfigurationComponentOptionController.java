package com.cardealership.controller;

import lombok.RequiredArgsConstructor;
import com.cardealership.dto.ConfigurationComponentOptionCreateRequestDto;
import com.cardealership.dto.ConfigurationComponentOptionResponseDto;
import com.cardealership.persistence.service.ConfigurationComponentOptionDbService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/db/options")
@RequiredArgsConstructor
public class ConfigurationComponentOptionController {

    private final ConfigurationComponentOptionDbService service;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public List<ConfigurationComponentOptionResponseDto> getAllOptions() {
        return service.getAllOptions();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public ConfigurationComponentOptionResponseDto create(
            @RequestBody ConfigurationComponentOptionCreateRequestDto request
    ) {
        return service.createOption(request);
    }
}