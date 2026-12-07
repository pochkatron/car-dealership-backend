package com.cardealership.domain.order;

public enum CustomCarOrderStatus {
    CREATED,
    APPROVED_BY_WAREHOUSE,
    AWAITING_PAYMENT,
    PAID,
    AWAITING_DELIVERY,
    READY_FOR_PICKUP,
    COMPLETED,
    CANCELED
}