package com.cardealership.storage.dto;

import java.util.List;
import java.util.UUID;

public record AssemblyOrderUpdateRequestDto(
        UUID carId,
        UUID carModelId,
        UUID responsibleWarehouseUserId,
        String traceId,
        String status,
        List<AssemblyOrderRequiredPartDto> requiredParts
) {
}
