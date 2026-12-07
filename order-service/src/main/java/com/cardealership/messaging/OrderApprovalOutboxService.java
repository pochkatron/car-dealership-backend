package com.cardealership.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import com.cardealership.events.OrderSentForApprovalEvent;
import com.cardealership.events.OrderType;
import com.cardealership.events.RequiredPartEventDto;
import com.cardealership.persistence.entity.AvailableCarOrderEntity;
import com.cardealership.persistence.entity.ConfigurationComponentOptionEntity;
import com.cardealership.persistence.entity.CustomCarOrderEntity;
import com.cardealership.persistence.entity.OutboxEventEntity;
import com.cardealership.persistence.repository.OutboxEventRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderApprovalOutboxService {

    private final OutboxEventRepository repository;
    private final ObjectMapper objectMapper;
    private final OrderApprovalEventPublisher publisher;

    @Value("${app.outbox.publisher.enabled:true}")
    private boolean publisherEnabled;

    public void saveAvailableCarOrderSentForApproval(AvailableCarOrderEntity order) {
        OrderSentForApprovalEvent event = new OrderSentForApprovalEvent(
                UUID.randomUUID(),
                order.getId(),
                OrderType.AVAILABLE_CAR_ORDER,
                UUID.randomUUID().toString(),
                Instant.now(),
                order.getCar().getId(),
                null,
                List.of()
        );

        saveEvent(event, OrderType.AVAILABLE_CAR_ORDER);
    }

    public void saveCustomCarOrderSentForApproval(CustomCarOrderEntity order) {
        List<RequiredPartEventDto> requiredParts = order.getConfiguration().getSelectedOptions()
                .stream()
                .map(this::toRequiredPart)
                .toList();

        OrderSentForApprovalEvent event = new OrderSentForApprovalEvent(
                UUID.randomUUID(),
                order.getId(),
                OrderType.CUSTOM_CAR_ORDER,
                UUID.randomUUID().toString(),
                Instant.now(),
                null,
                order.getConfiguration().getCarModel().getId(),
                requiredParts
        );

        saveEvent(event, OrderType.CUSTOM_CAR_ORDER);
    }

    @Scheduled(fixedDelayString = "${app.outbox.publisher.fixed-delay:5000}")
    @Transactional
    public void publishPendingEvents() {
        if (!publisherEnabled) {
            return;
        }

        repository.findTop20ByPublishedFalseAndRemovedFalseOrderByCreatedAtAsc()
                .forEach(this::publishOne);
    }

    private RequiredPartEventDto toRequiredPart(ConfigurationComponentOptionEntity option) {
        return new RequiredPartEventDto(option.getId(), option.getId(), 1);
    }

    private void saveEvent(OrderSentForApprovalEvent event, OrderType orderType) {
        OutboxEventEntity entity = new OutboxEventEntity();
        entity.setEventId(event.eventId());
        entity.setEventType(OutboxEventType.ORDER_SENT_FOR_APPROVAL.name());
        entity.setAggregateId(event.orderId());
        entity.setAggregateType(orderType.name());
        entity.setTraceId(event.traceId());
        entity.setPayload(writePayload(event));
        entity.setPublished(false);
        repository.save(entity);
    }

    private void publishOne(OutboxEventEntity entity) {
        OrderSentForApprovalEvent event = readPayload(entity.getPayload());
        publisher.publish(event);
        entity.setPublished(true);
        entity.setPublishedAt(Instant.now());
        repository.save(entity);
    }

    private String writePayload(OrderSentForApprovalEvent event) {
        try {
            return objectMapper.writeValueAsString(event);
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Failed to serialize outbox event", exception);
        }
    }

    private OrderSentForApprovalEvent readPayload(String payload) {
        try {
            return objectMapper.readValue(payload, OrderSentForApprovalEvent.class);
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Failed to deserialize outbox event", exception);
        }
    }
}
