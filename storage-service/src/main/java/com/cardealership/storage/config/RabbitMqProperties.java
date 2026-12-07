package com.cardealership.storage.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.rabbitmq")
public record RabbitMqProperties(
        String exchange,
        String orderSentRoutingKey,
        String orderApprovedRoutingKey,
        String orderRejectedRoutingKey,
        String storageApprovalQueue,
        String orderApprovedQueue,
        String orderRejectedQueue
) {
}
