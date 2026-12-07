package com.cardealership.storage.messaging;

import lombok.RequiredArgsConstructor;
import com.cardealership.events.OrderApprovedEvent;
import com.cardealership.events.OrderRejectedEvent;
import com.cardealership.events.OrderSentForApprovalEvent;
import com.cardealership.events.OrderType;
import com.cardealership.events.RequiredPartEventDto;
import com.cardealership.storage.domain.AssemblyOrderStatus;
import com.cardealership.storage.entity.AssemblyOrderEntity;
import com.cardealership.storage.entity.AssemblyOrderRequiredPartEntity;
import com.cardealership.storage.entity.StorageCarEntity;
import com.cardealership.storage.entity.StoragePartEntity;
import com.cardealership.storage.repository.AssemblyOrderRepository;
import com.cardealership.storage.repository.StorageCarRepository;
import com.cardealership.storage.repository.StoragePartRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderSentForApprovalEventHandler {

    private final ProcessedEventService processedEventService;
    private final AssemblyOrderRepository assemblyOrderRepository;
    private final StorageCarRepository storageCarRepository;
    private final StoragePartRepository storagePartRepository;
    private final StorageOrderResultPublisher resultPublisher;

    @Transactional
    public void handle(OrderSentForApprovalEvent event) {
        if (processedEventService.isProcessed(event.eventId())) {
            return;
        }

        Optional<AssemblyOrderEntity> existingAssemblyOrder = assemblyOrderRepository
                .findBySourceOrderIdAndSourceOrderTypeAndRemovedFalse(event.orderId(), event.orderType().name());

        if (existingAssemblyOrder.isPresent()) {
            processedEventService.markProcessed(event.eventId(), "OrderSentForApproval");
            return;
        }

        StorageDecision decision = processStorageOperation(event);
        AssemblyOrderEntity assemblyOrder = createAssemblyOrder(event, decision.status());
        assemblyOrderRepository.save(assemblyOrder);

        if (decision.approved()) {
            resultPublisher.publishApproved(new OrderApprovedEvent(
                    UUID.randomUUID(),
                    event.orderId(),
                    event.orderType(),
                    event.traceId(),
                    Instant.now(),
                    decision.reason()
            ));
        } else {
            resultPublisher.publishRejected(new OrderRejectedEvent(
                    UUID.randomUUID(),
                    event.orderId(),
                    event.orderType(),
                    event.traceId(),
                    Instant.now(),
                    decision.reason()
            ));
        }

        processedEventService.markProcessed(event.eventId(), "OrderSentForApproval");
    }

    private StorageDecision processStorageOperation(OrderSentForApprovalEvent event) {
        if (event.orderType() == OrderType.AVAILABLE_CAR_ORDER) {
            return processAvailableCarOrder(event);
        }

        if (event.orderType() == OrderType.CUSTOM_CAR_ORDER) {
            return processCustomCarOrder(event);
        }

        return StorageDecision.rejected("Unsupported order type");
    }

    private StorageDecision processAvailableCarOrder(OrderSentForApprovalEvent event) {
        if (event.carId() == null) {
            return StorageDecision.rejected("Car id is required");
        }

        StorageCarEntity car = storageCarRepository.findById(event.carId())
                .filter(storageCar -> !storageCar.isRemoved())
                .orElse(null);

        if (car == null) {
            return StorageDecision.rejected("Car not found in storage");
        }

        if (!car.isAvailable() || car.getQuantity() <= 0) {
            return StorageDecision.rejected("Car is not available");
        }

        car.setQuantity(car.getQuantity() - 1);
        car.setAvailable(car.getQuantity() > 0);
        storageCarRepository.save(car);

        return StorageDecision.approved("Car reserved by storage");
    }

    private StorageDecision processCustomCarOrder(OrderSentForApprovalEvent event) {
        List<RequiredPartEventDto> requiredParts = event.requiredParts() == null ? List.of() : event.requiredParts();

        for (RequiredPartEventDto requiredPart : requiredParts) {
            StoragePartEntity part = findStoragePart(requiredPart).orElse(null);

            if (part == null) {
                return StorageDecision.rejected("Required part not found: " + requiredPart.stablePartId());
            }

            if (part.getQuantity() < requiredPart.quantity()) {
                return StorageDecision.rejected("Not enough required part quantity: " + requiredPart.stablePartId());
            }
        }

        for (RequiredPartEventDto requiredPart : requiredParts) {
            StoragePartEntity part = findStoragePart(requiredPart)
                    .orElseThrow(() -> new RuntimeException("Required part disappeared during processing"));
            part.setQuantity(part.getQuantity() - requiredPart.quantity());
            storagePartRepository.save(part);
        }

        return StorageDecision.approved("Required parts reserved by storage");
    }

    private Optional<StoragePartEntity> findStoragePart(RequiredPartEventDto requiredPart) {
        if (requiredPart.partId() != null) {
            return storagePartRepository.findById(requiredPart.partId())
                    .filter(part -> !part.isRemoved());
        }

        return storagePartRepository.findByStablePartIdAndRemovedFalse(requiredPart.stablePartId());
    }

    private AssemblyOrderEntity createAssemblyOrder(OrderSentForApprovalEvent event, AssemblyOrderStatus status) {
        AssemblyOrderEntity entity = new AssemblyOrderEntity();
        entity.setSourceOrderId(event.orderId());
        entity.setSourceOrderType(event.orderType().name());
        entity.setCarId(event.carId());
        entity.setCarModelId(event.carModelId());
        entity.setTraceId(event.traceId());
        entity.setStatus(status);
        entity.setRequiredParts(toRequiredPartEntities(event.requiredParts()));
        return entity;
    }

    private List<AssemblyOrderRequiredPartEntity> toRequiredPartEntities(List<RequiredPartEventDto> requiredParts) {
        if (requiredParts == null) {
            return List.of();
        }

        return requiredParts.stream()
                .map(requiredPart -> {
                    AssemblyOrderRequiredPartEntity entity = new AssemblyOrderRequiredPartEntity();
                    entity.setPartId(requiredPart.partId());
                    entity.setStablePartId(requiredPart.stablePartId());
                    entity.setQuantity(requiredPart.quantity());
                    return entity;
                })
                .toList();
    }

    private record StorageDecision(boolean approved, AssemblyOrderStatus status, String reason) {

        static StorageDecision approved(String reason) {
            return new StorageDecision(true, AssemblyOrderStatus.ASSEMBLED, reason);
        }

        static StorageDecision rejected(String reason) {
            return new StorageDecision(false, AssemblyOrderStatus.FAIL, reason);
        }
    }
}
