package com.cardealership.storage.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record StoragePartCreateRequestDto(
        UUID stablePartId,
        String name,
        BigDecimal price,
        int quantity
) {
}
