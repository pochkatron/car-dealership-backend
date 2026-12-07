package com.cardealership.persistence.service;

import lombok.RequiredArgsConstructor;
import com.cardealership.domain.order.AvailableCarOrderStatus;
import com.cardealership.dto.AvailableCarOrderCreateRequestDto;
import com.cardealership.dto.AvailableCarOrderResponseDto;
import com.cardealership.mapper.AvailableCarOrderMapper;
import com.cardealership.messaging.OrderApprovalOutboxService;
import com.cardealership.persistence.entity.AvailableCarOrderEntity;
import com.cardealership.persistence.entity.CarEntity;
import com.cardealership.persistence.entity.UserEntity;
import com.cardealership.persistence.repository.AvailableCarOrderRepository;
import com.cardealership.persistence.repository.CarJpaRepository;
import com.cardealership.persistence.repository.UserRepository;
import com.cardealership.security.CurrentUserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AvailableCarOrderDbService {

    private final AvailableCarOrderRepository repository;
    private final UserRepository userRepository;
    private final CarJpaRepository carRepository;
    private final AvailableCarOrderMapper mapper;
    private final CurrentUserService currentUserService;
    private final OrderApprovalOutboxService outboxService;

    public List<AvailableCarOrderResponseDto> getAllOrders() {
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

    public AvailableCarOrderResponseDto getOrderById(UUID orderId) {
        AvailableCarOrderEntity order = repository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Available car order not found"));

        return mapper.toDto(order);
    }

    public AvailableCarOrderResponseDto createOrder(AvailableCarOrderCreateRequestDto request) {
        UserEntity client = currentUserService.getCurrentUser();

        UserEntity manager = userRepository.findById(request.getManagerId())
                .orElseThrow(() -> new RuntimeException("Manager not found"));

        CarEntity car = carRepository.findById(request.getCarId())
                .orElseThrow(() -> new RuntimeException("Car not found"));

        AvailableCarOrderEntity entity = new AvailableCarOrderEntity();
        entity.setClient(client);
        entity.setManager(manager);
        entity.setCar(car);

        if (request.getStatus() == null || request.getStatus().isBlank()) {
            entity.setStatus(AvailableCarOrderStatus.CREATED);
        } else {
            entity.setStatus(AvailableCarOrderStatus.valueOf(request.getStatus()));
        }

        AvailableCarOrderEntity saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    public AvailableCarOrderResponseDto cancelOrder(UUID orderId) {
        AvailableCarOrderEntity order = repository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Available car order not found"));

        order.setStatus(AvailableCarOrderStatus.CANCELED);

        AvailableCarOrderEntity saved = repository.save(order);
        return mapper.toDto(saved);
    }

    @Transactional
    public AvailableCarOrderResponseDto markAsPaid(UUID orderId) {
        AvailableCarOrderEntity order = repository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Available car order not found"));

        order.setStatus(AvailableCarOrderStatus.PAID);
        AvailableCarOrderEntity saved = repository.save(order);
        outboxService.saveAvailableCarOrderSentForApproval(saved);

        return mapper.toDto(saved);
    }
}
