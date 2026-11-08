package org.example.storage.dto;

import java.math.BigDecimal;

public record StorageCarCreateRequestDto(
        String brand,
        String modelName,
        String color,
        BigDecimal price,
        boolean available,
        int quantity
) {
}
