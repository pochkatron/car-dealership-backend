package com.cardealership.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record AvailableStorageCarResponseDto(
        UUID id,
        String brand,
        String modelName,
        String color,
        BigDecimal price,
        boolean available,
        int quantity
) {
}
