package com.cardealership.storage.dto;

import java.util.UUID;

public record AssemblyOrderRequiredPartDto(
        UUID partId,
        UUID stablePartId,
        int quantity
) {
}
