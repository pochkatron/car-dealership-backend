package com.cardealership.persistence.service;

import lombok.RequiredArgsConstructor;
import com.cardealership.dto.CarModelCreateRequestDto;
import com.cardealership.dto.CarModelResponseDto;
import com.cardealership.mapper.CarModelMapper;
import com.cardealership.persistence.entity.CarModelEntity;
import com.cardealership.persistence.repository.CarModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarModelDbService {

    private final CarModelRepository carModelRepository;
    private final CarModelMapper carModelMapper;

    public List<CarModelResponseDto> getAllModels() {
        return carModelRepository.findAll()
                .stream()
                .map(carModelMapper::toDto)
                .toList();
    }

    public CarModelResponseDto createModel(CarModelCreateRequestDto request) {
        CarModelEntity entity = carModelMapper.toEntity(request);
        CarModelEntity saved = carModelRepository.save(entity);
        return carModelMapper.toDto(saved);
    }
}