package com.cardealership.events;

import java.util.UUID;

public record RequiredPartEventDto(
        UUID partId,
        UUID stablePartId,
        int quantity
) {
}
