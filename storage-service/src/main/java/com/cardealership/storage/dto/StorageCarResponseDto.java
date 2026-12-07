package com.cardealership.storage.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record StorageCarResponseDto(
        UUID id,
        String brand,
        String modelName,
        String color,
        BigDecimal price,
        boolean available,
        int quantity,
        Instant createdAt,
        Instant updatedAt,
        boolean removed
) {
}
