package com.cardealership.controller;

import lombok.RequiredArgsConstructor;
import com.cardealership.dto.BaseConfigurationCreateRequestDto;
import com.cardealership.dto.BaseConfigurationResponseDto;
import com.cardealership.persistence.service.BaseConfigurationDbService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/db/configurations")
@RequiredArgsConstructor
public class BaseConfigurationController {

    private final BaseConfigurationDbService service;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public List<BaseConfigurationResponseDto> getConfigurations(
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String componentName
    ) {
        return service.getConfigurations(brand, componentName);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public BaseConfigurationResponseDto create(
            @RequestBody BaseConfigurationCreateRequestDto request
    ) {
        return service.createConfiguration(request);
    }
}