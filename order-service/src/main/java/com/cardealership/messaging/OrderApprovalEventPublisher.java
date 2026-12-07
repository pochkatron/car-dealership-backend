package com.cardealership.messaging;

import lombok.RequiredArgsConstructor;
import com.cardealership.config.RabbitMqProperties;
import com.cardealership.events.OrderSentForApprovalEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderApprovalEventPublisher {

    private final RabbitTemplate rabbitTemplate;
    private final RabbitMqProperties rabbitMqProperties;

    public void publish(OrderSentForApprovalEvent event) {
        rabbitTemplate.convertAndSend(
                rabbitMqProperties.exchange(),
                rabbitMqProperties.orderSentRoutingKey(),
                event
        );
    }
}
