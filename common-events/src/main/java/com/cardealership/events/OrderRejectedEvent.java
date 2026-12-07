package com.cardealership.events;

import java.time.Instant;
import java.util.UUID;

public record OrderRejectedEvent(
        UUID eventId,
        UUID orderId,
        OrderType orderType,
        String traceId,
        Instant timestamp,
        String reason
) {
}
