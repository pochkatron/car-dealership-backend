package org.example.messaging;

import lombok.RequiredArgsConstructor;
import org.example.domain.order.AvailableCarOrderStatus;
import org.example.domain.order.CustomCarOrderStatus;
import org.example.events.OrderApprovedEvent;
import org.example.events.OrderRejectedEvent;
import org.example.events.OrderType;
import org.example.persistence.entity.AvailableCarOrderEntity;
import org.example.persistence.entity.CustomCarOrderEntity;
import org.example.persistence.repository.AvailableCarOrderRepository;
import org.example.persistence.repository.CustomCarOrderRepository;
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
