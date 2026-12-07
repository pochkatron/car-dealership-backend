package com.cardealership.storage.messaging;

import lombok.RequiredArgsConstructor;
import com.cardealership.events.OrderSentForApprovalEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderSentForApprovalEventListener {

    private final OrderSentForApprovalEventHandler handler;

    @RabbitListener(queues = "${app.rabbitmq.storage-approval-queue}")
    public void onOrderSentForApproval(OrderSentForApprovalEvent event) {
        handler.handle(event);
    }
}
