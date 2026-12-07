package com.cardealership.storage.service;

import lombok.RequiredArgsConstructor;
import com.cardealership.storage.dto.StorageCarCreateRequestDto;
import com.cardealership.storage.dto.StorageCarResponseDto;
import com.cardealership.storage.entity.StorageCarEntity;
import com.cardealership.storage.repository.StorageCarRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StorageCarService {

    private final StorageCarRepository repository;

    @Transactional(readOnly = true)
    public List<StorageCarResponseDto> getAll() {
        return repository.findByRemovedFalse()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public StorageCarResponseDto getById(UUID id) {
        return toDto(repository.findById(id)
                .filter(car -> !car.isRemoved())
                .orElseThrow(() -> new RuntimeException("Storage car not found")));
    }

    @Transactional
    public StorageCarResponseDto create(StorageCarCreateRequestDto request) {
        StorageCarEntity entity = new StorageCarEntity();
        applyRequest(entity, request);
        return toDto(repository.save(entity));
    }

    @Transactional
    public StorageCarResponseDto update(UUID id, StorageCarCreateRequestDto request) {
        StorageCarEntity entity = repository.findById(id)
                .filter(car -> !car.isRemoved())
                .orElseThrow(() -> new RuntimeException("Storage car not found"));
        applyRequest(entity, request);
        return toDto(repository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        StorageCarEntity entity = repository.findById(id)
                .filter(car -> !car.isRemoved())
                .orElseThrow(() -> new RuntimeException("Storage car not found"));
        entity.setRemoved(true);
        repository.save(entity);
    }

    private void applyRequest(StorageCarEntity entity, StorageCarCreateRequestDto request) {
        entity.setBrand(request.brand());
        entity.setModelName(request.modelName());
        entity.setColor(request.color());
        entity.setPrice(request.price());
        entity.setAvailable(request.available());
        entity.setQuantity(request.quantity());
    }

    private StorageCarResponseDto toDto(StorageCarEntity entity) {
        return new StorageCarResponseDto(
                entity.getId(),
                entity.getBrand(),
                entity.getModelName(),
                entity.getColor(),
                entity.getPrice(),
                entity.isAvailable(),
                entity.getQuantity(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                entity.isRemoved()
        );
    }
}
