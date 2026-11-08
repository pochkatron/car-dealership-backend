package org.example.storage.service;

import lombok.RequiredArgsConstructor;
import org.example.storage.domain.AssemblyOrderStatus;
import org.example.storage.dto.AssemblyOrderCreateRequestDto;
import org.example.storage.dto.AssemblyOrderRequiredPartDto;
import org.example.storage.dto.AssemblyOrderResponseDto;
import org.example.storage.dto.AssemblyOrderUpdateRequestDto;
import org.example.storage.entity.AssemblyOrderEntity;
import org.example.storage.entity.AssemblyOrderRequiredPartEntity;
import org.example.storage.repository.AssemblyOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AssemblyOrderService {

    private final AssemblyOrderRepository repository;

    @Transactional(readOnly = true)
    public List<AssemblyOrderResponseDto> getAll() {
        return repository.findByRemovedFalse()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public AssemblyOrderResponseDto getById(UUID id) {
        return toDto(repository.findByIdAndRemovedFalse(id)
                .orElseThrow(() -> new RuntimeException("Assembly order not found")));
    }

    @Transactional
    public AssemblyOrderResponseDto create(AssemblyOrderCreateRequestDto request) {
        AssemblyOrderEntity entity = new AssemblyOrderEntity();
        entity.setSourceOrderId(request.sourceOrderId());
        entity.setSourceOrderType(request.sourceOrderType());
        entity.setStatus(parseStatusOrDefault(request.status()));
        applyMutableFields(entity, request.carId(), request.carModelId(), request.responsibleWarehouseUserId(),
                request.traceId(), request.requiredParts());
        return toDto(repository.save(entity));
    }

    @Transactional
    public AssemblyOrderResponseDto update(UUID id, AssemblyOrderUpdateRequestDto request) {
        AssemblyOrderEntity entity = repository.findByIdAndRemovedFalse(id)
                .orElseThrow(() -> new RuntimeException("Assembly order not found"));

        if (request.status() != null && !request.status().isBlank()) {
            entity.setStatus(AssemblyOrderStatus.valueOf(request.status()));
        }

        applyMutableFields(entity, request.carId(), request.carModelId(), request.responsibleWarehouseUserId(),
                request.traceId(), request.requiredParts());
        return toDto(repository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        AssemblyOrderEntity entity = repository.findByIdAndRemovedFalse(id)
                .orElseThrow(() -> new RuntimeException("Assembly order not found"));
        entity.setRemoved(true);
        repository.save(entity);
    }

    private AssemblyOrderStatus parseStatusOrDefault(String status) {
        if (status == null || status.isBlank()) {
            return AssemblyOrderStatus.CREATED;
        }
        return AssemblyOrderStatus.valueOf(status);
    }

    private void applyMutableFields(AssemblyOrderEntity entity,
                                    UUID carId,
                                    UUID carModelId,
                                    UUID responsibleWarehouseUserId,
                                    String traceId,
                                    List<AssemblyOrderRequiredPartDto> requiredParts) {
        entity.setCarId(carId);
        entity.setCarModelId(carModelId);
        entity.setResponsibleWarehouseUserId(responsibleWarehouseUserId);
        entity.setTraceId(traceId);
        entity.setRequiredParts(toRequiredPartEntities(requiredParts));
    }

    private List<AssemblyOrderRequiredPartEntity> toRequiredPartEntities(List<AssemblyOrderRequiredPartDto> dtos) {
        if (dtos == null) {
            return new ArrayList<>();
        }

        return dtos.stream()
                .map(dto -> {
                    AssemblyOrderRequiredPartEntity entity = new AssemblyOrderRequiredPartEntity();
                    entity.setPartId(dto.partId());
                    entity.setStablePartId(dto.stablePartId());
                    entity.setQuantity(dto.quantity());
                    return entity;
                })
                .toList();
    }

    private AssemblyOrderResponseDto toDto(AssemblyOrderEntity entity) {
        return new AssemblyOrderResponseDto(
                entity.getId(),
                entity.getSourceOrderId(),
                entity.getSourceOrderType(),
                entity.getCarId(),
                entity.getCarModelId(),
                entity.getResponsibleWarehouseUserId(),
                entity.getTraceId(),
                entity.getStatus().name(),
                entity.getRequiredParts().stream()
                        .map(part -> new AssemblyOrderRequiredPartDto(
                                part.getPartId(),
                                part.getStablePartId(),
                                part.getQuantity()
                        ))
                        .toList(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                entity.isRemoved()
        );
    }
}
