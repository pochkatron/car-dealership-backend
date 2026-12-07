package com.cardealership.persistence.service;

import lombok.RequiredArgsConstructor;
import com.cardealership.dto.CarCreateRequestDto;
import com.cardealership.dto.CarResponseDto;
import com.cardealership.mapper.CarMapper;
import com.cardealership.persistence.entity.CarEntity;
import com.cardealership.persistence.repository.CarJpaRepository;
import com.cardealership.persistence.specification.CarSpecifications;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarDbService {

    private final CarJpaRepository carJpaRepository;
    private final CarMapper carMapper;

    public List<CarResponseDto> getAllCars() {
        return carJpaRepository.findAll()
                .stream()
                .map(carMapper::toDto)
                .toList();
    }

    public List<CarResponseDto> getAvailableCars() {
        return carJpaRepository.findByAvailableTrue()
                .stream()
                .map(carMapper::toDto)
                .toList();
    }

    public CarResponseDto createCar(CarCreateRequestDto request) {
        CarEntity entity = carMapper.toEntity(request);
        CarEntity saved = carJpaRepository.save(entity);
        return carMapper.toDto(saved);
    }

    public List<CarResponseDto> getFilteredCars(
            String brand,
            Boolean available,
            BigDecimal minPrice,
            BigDecimal maxPrice
    ) {
        Specification<CarEntity> spec = (root, query, cb) -> cb.conjunction();

        if (brand != null && !brand.isBlank()) {
            spec = spec.and(CarSpecifications.hasBrand(brand));
        }

        if (available != null) {
            spec = spec.and(CarSpecifications.isAvailable(available));
        }

        if (minPrice != null || maxPrice != null) {
            spec = spec.and(CarSpecifications.priceBetween(minPrice, maxPrice));
        }

        return carJpaRepository.findAll(spec)
                .stream()
                .map(carMapper::toDto)
                .toList();
    }
}