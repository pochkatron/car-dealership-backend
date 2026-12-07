package com.cardealership.persistence.service;

import lombok.RequiredArgsConstructor;
import com.cardealership.domain.order.CustomCarOrderStatus;
import com.cardealership.dto.CustomCarOrderCreateRequestDto;
import com.cardealership.dto.CustomCarOrderResponseDto;
import com.cardealership.mapper.CustomCarOrderMapper;
import com.cardealership.messaging.OrderApprovalOutboxService;
import com.cardealership.persistence.entity.BaseConfigurationEntity;
import com.cardealership.persistence.entity.CustomCarOrderEntity;
import com.cardealership.persistence.entity.UserEntity;
import com.cardealership.persistence.repository.BaseConfigurationRepository;
import com.cardealership.persistence.repository.CustomCarOrderRepository;
import com.cardealership.persistence.repository.UserRepository;
import com.cardealership.security.CurrentUserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomCarOrderDbService {

    private final CustomCarOrderRepository repository;
    private final UserRepository userRepository;
    private final BaseConfigurationRepository configurationRepository;
    private final CustomCarOrderMapper mapper;
    private final CurrentUserService currentUserService;
    private final OrderApprovalOutboxService outboxService;

    public List<CustomCarOrderResponseDto> getAllOrders() {
        if (currentUserService.isAdmin() || currentUserService.isManager()) {
            return repository.findAll()
                    .stream()
                    .map(mapper::toDto)
                    .toList();
        }

        UserEntity currentUser = currentUserService.getCurrentUser();

        return repository.findByClientId(currentUser.getId())
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public CustomCarOrderResponseDto getOrderById(UUID orderId) {
        CustomCarOrderEntity order = repository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Custom car order not found"));

        return mapper.toDto(order);
    }

    public CustomCarOrderResponseDto createOrder(CustomCarOrderCreateRequestDto request) {
        UserEntity client = currentUserService.getCurrentUser();

        UserEntity manager = userRepository.findById(request.getManagerId())
                .orElseThrow(() -> new RuntimeException("Manager not found"));

        BaseConfigurationEntity configuration = configurationRepository.findById(request.getConfigurationId())
                .orElseThrow(() -> new RuntimeException("Configuration not found"));

        CustomCarOrderEntity entity = new CustomCarOrderEntity();
        entity.setClient(client);
        entity.setManager(manager);
        entity.setConfiguration(configuration);

        if (request.getStatus() == null || request.getStatus().isBlank()) {
            entity.setStatus(CustomCarOrderStatus.CREATED);
        } else {
            entity.setStatus(CustomCarOrderStatus.valueOf(request.getStatus()));
        }

        CustomCarOrderEntity saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    public CustomCarOrderResponseDto cancelOrder(UUID orderId) {
        CustomCarOrderEntity order = repository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Custom car order not found"));

        order.setStatus(CustomCarOrderStatus.CANCELED);

        CustomCarOrderEntity saved = repository.save(order);
        return mapper.toDto(saved);
    }

    public CustomCarOrderResponseDto approveByWarehouse(UUID orderId) {
        CustomCarOrderEntity order = repository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Custom car order not found"));

        order.setStatus(CustomCarOrderStatus.APPROVED_BY_WAREHOUSE);

        CustomCarOrderEntity saved = repository.save(order);
        return mapper.toDto(saved);
    }

    public CustomCarOrderResponseDto sendToPayment(UUID orderId) {
        CustomCarOrderEntity order = repository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Custom car order not found"));

        order.setStatus(CustomCarOrderStatus.AWAITING_PAYMENT);

        CustomCarOrderEntity saved = repository.save(order);
        return mapper.toDto(saved);
    }

    @Transactional
    public CustomCarOrderResponseDto markAsPaid(UUID orderId) {
        CustomCarOrderEntity order = repository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Custom car order not found"));

        order.setStatus(CustomCarOrderStatus.PAID);

        CustomCarOrderEntity saved = repository.save(order);
        outboxService.saveCustomCarOrderSentForApproval(saved);
        return mapper.toDto(saved);
    }

    public CustomCarOrderResponseDto markAsReadyForPickup(UUID orderId) {
        CustomCarOrderEntity order = repository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Custom car order not found"));

        order.setStatus(CustomCarOrderStatus.READY_FOR_PICKUP);

        CustomCarOrderEntity saved = repository.save(order);
        return mapper.toDto(saved);
    }

    public CustomCarOrderResponseDto completeOrder(UUID orderId) {
        CustomCarOrderEntity order = repository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Custom car order not found"));

        order.setStatus(CustomCarOrderStatus.COMPLETED);

        CustomCarOrderEntity saved = repository.save(order);
        return mapper.toDto(saved);
    }
}
