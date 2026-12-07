package com.cardealership.storage.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record StoragePartResponseDto(
        UUID id,
        UUID stablePartId,
        String name,
        BigDecimal price,
        int quantity,
        Instant createdAt,
        Instant updatedAt,
        boolean removed
) {
}
