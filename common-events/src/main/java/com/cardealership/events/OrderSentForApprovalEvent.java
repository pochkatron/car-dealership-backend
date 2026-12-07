package com.cardealership.events;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record OrderSentForApprovalEvent(
        UUID eventId,
        UUID orderId,
        OrderType orderType,
        String traceId,
        Instant timestamp,
        UUID carId,
        UUID carModelId,
        List<RequiredPartEventDto> requiredParts
) {
}
