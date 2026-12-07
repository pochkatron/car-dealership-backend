package com.cardealership.messaging;

import lombok.RequiredArgsConstructor;
import com.cardealership.domain.order.AvailableCarOrderStatus;
import com.cardealership.domain.order.CustomCarOrderStatus;
import com.cardealership.events.OrderApprovedEvent;
import com.cardealership.events.OrderRejectedEvent;
import com.cardealership.events.OrderType;
import com.cardealership.persistence.entity.AvailableCarOrderEntity;
import com.cardealership.persistence.entity.CustomCarOrderEntity;
import com.cardealership.persistence.repository.AvailableCarOrderRepository;
import com.cardealership.persistence.repository.CustomCarOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderResultEventHandler {

    private final ProcessedEventService processedEventService;
    private final AvailableCarOrderRepository availableOrderRepository;
    private final CustomCarOrderRepository customOrderRepository;

    @Transactional
    public void handleApproved(OrderApprovedEvent event) {
        if (processedEventService.isProcessed(event.eventId())) {
            return;
        }

        if (event.orderType() == OrderType.AVAILABLE_CAR_ORDER) {
            AvailableCarOrderEntity order = availableOrderRepository.findById(event.orderId())
                    .orElseThrow(() -> new RuntimeException("Available car order not found"));
            order.setStatus(AvailableCarOrderStatus.READY_FOR_PICKUP);
            availableOrderRepository.save(order);
        } else {
            CustomCarOrderEntity order = customOrderRepository.findById(event.orderId())
                    .orElseThrow(() -> new RuntimeException("Custom car order not found"));
            order.setStatus(CustomCarOrderStatus.READY_FOR_PICKUP);
            customOrderRepository.save(order);
        }

        processedEventService.markProcessed(event.eventId(), "storage-service");
    }

    @Transactional
    public void handleRejected(OrderRejectedEvent event) {
        if (processedEventService.isProcessed(event.eventId())) {
            return;
        }

        if (event.orderType() == OrderType.AVAILABLE_CAR_ORDER) {
            AvailableCarOrderEntity order = availableOrderRepository.findById(event.orderId())
                    .orElseThrow(() -> new RuntimeException("Available car order not found"));
            order.setStatus(AvailableCarOrderStatus.CANCELED);
            availableOrderRepository.save(order);
        } else {
            CustomCarOrderEntity order = customOrderRepository.findById(event.orderId())
                    .orElseThrow(() -> new RuntimeException("Custom car order not found"));
            order.setStatus(CustomCarOrderStatus.CANCELED);
            customOrderRepository.save(order);
        }

        processedEventService.markProcessed(event.eventId(), "storage-service");
    }
}
