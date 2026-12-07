package com.cardealership.messaging;

import lombok.RequiredArgsConstructor;
import com.cardealership.events.OrderApprovedEvent;
import com.cardealership.events.OrderRejectedEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderResultEventListener {

    private final OrderResultEventHandler handler;

    @RabbitListener(queues = "${app.rabbitmq.order-approved-queue}")
    public void onOrderApproved(OrderApprovedEvent event) {
        handler.handleApproved(event);
    }

    @RabbitListener(queues = "${app.rabbitmq.order-rejected-queue}")
    public void onOrderRejected(OrderRejectedEvent event) {
        handler.handleRejected(event);
    }
}
