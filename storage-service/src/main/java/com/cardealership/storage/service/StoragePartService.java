package com.cardealership.storage.service;

import lombok.RequiredArgsConstructor;
import com.cardealership.storage.dto.StoragePartCreateRequestDto;
import com.cardealership.storage.dto.StoragePartResponseDto;
import com.cardealership.storage.entity.StoragePartEntity;
import com.cardealership.storage.repository.StoragePartRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StoragePartService {

    private final StoragePartRepository repository;

    @Transactional(readOnly = true)
    public List<StoragePartResponseDto> getAll() {
        return repository.findByRemovedFalse()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public StoragePartResponseDto getById(UUID id) {
        return toDto(repository.findById(id)
                .filter(part -> !part.isRemoved())
                .orElseThrow(() -> new RuntimeException("Storage part not found")));
    }

    @Transactional
    public StoragePartResponseDto create(StoragePartCreateRequestDto request) {
        StoragePartEntity entity = new StoragePartEntity();
        applyRequest(entity, request);
        return toDto(repository.save(entity));
    }

    @Transactional
    public StoragePartResponseDto update(UUID id, StoragePartCreateRequestDto request) {
        StoragePartEntity entity = repository.findById(id)
                .filter(part -> !part.isRemoved())
                .orElseThrow(() -> new RuntimeException("Storage part not found"));
        applyRequest(entity, request);
        return toDto(repository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        StoragePartEntity entity = repository.findById(id)
                .filter(part -> !part.isRemoved())
                .orElseThrow(() -> new RuntimeException("Storage part not found"));
        entity.setRemoved(true);
        repository.save(entity);
    }

    private void applyRequest(StoragePartEntity entity, StoragePartCreateRequestDto request) {
        entity.setStablePartId(request.stablePartId());
        entity.setName(request.name());
        entity.setPrice(request.price());
        entity.setQuantity(request.quantity());
    }

    private StoragePartResponseDto toDto(StoragePartEntity entity) {
        return new StoragePartResponseDto(
                entity.getId(),
                entity.getStablePartId(),
                entity.getName(),
                entity.getPrice(),
                entity.getQuantity(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                entity.isRemoved()
        );
    }
}
