package com.cardealership.controller;

import lombok.RequiredArgsConstructor;
import com.cardealership.dto.CarCreateRequestDto;
import com.cardealership.dto.CarResponseDto;
import com.cardealership.persistence.service.CarDbService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/db/cars")
@RequiredArgsConstructor
public class DbCarController {

    private final CarDbService carJpaService;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public List<CarResponseDto> getAllCars(
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) Boolean available,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice
    ) {
        return carJpaService.getFilteredCars(brand, available, minPrice, maxPrice);
    }

    @GetMapping("/available")
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public List<CarResponseDto> getAvailableCars() {
        return carJpaService.getAvailableCars();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public CarResponseDto createCar(@RequestBody CarCreateRequestDto request) {
        return carJpaService.createCar(request);
    }
}