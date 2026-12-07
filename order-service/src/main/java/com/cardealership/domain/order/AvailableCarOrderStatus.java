package com.cardealership.domain.order;

public enum AvailableCarOrderStatus {
    CREATED,
    APPROVED_BY_MANAGER,
    AWAITING_PAYMENT,
    PAID,
    READY_FOR_PICKUP,
    COMPLETED,
    CANCELED
}