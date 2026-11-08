package org.example.storage.messaging;

import lombok.RequiredArgsConstructor;
import org.example.events.OrderApprovedEvent;
import org.example.events.OrderRejectedEvent;
import org.example.storage.config.RabbitMqProperties;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StorageOrderResultPublisher {

    private final RabbitTemplate rabbitTemplate;
    private final RabbitMqProperties rabbitMqProperties;

    public void publishApproved(OrderApprovedEvent event) {
        rabbitTemplate.convertAndSend(
                rabbitMqProperties.exchange(),
                rabbitMqProperties.orderApprovedRoutingKey(),
                event
        );
    }

    public void publishRejected(OrderRejectedEvent event) {
        rabbitTemplate.convertAndSend(
                rabbitMqProperties.exchange(),
                rabbitMqProperties.orderRejectedRoutingKey(),
                event
        );
    }
}
