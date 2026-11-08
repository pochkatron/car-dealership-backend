package org.example.persistence.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.CarModelCreateRequestDto;
import org.example.dto.CarModelResponseDto;
import org.example.mapper.CarModelMapper;
import org.example.persistence.entity.CarModelEntity;
import org.example.persistence.repository.CarModelRepository;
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