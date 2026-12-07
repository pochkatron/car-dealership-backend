package com.cardealership.storage.dto;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record AssemblyOrderResponseDto(
        UUID id,
        UUID sourceOrderId,
        String sourceOrderType,
        UUID carId,
        UUID carModelId,
        UUID responsibleWarehouseUserId,
        String traceId,
        String status,
        List<AssemblyOrderRequiredPartDto> requiredParts,
        Instant createdAt,
        Instant updatedAt,
        boolean removed
) {
}
