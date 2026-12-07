package com.cardealership.security;

import lombok.RequiredArgsConstructor;
import com.cardealership.persistence.entity.AvailableCarOrderEntity;
import com.cardealership.persistence.entity.CustomCarOrderEntity;
import com.cardealership.persistence.repository.AvailableCarOrderRepository;
import com.cardealership.persistence.repository.CustomCarOrderRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component("orderSecurity")
@RequiredArgsConstructor
public class OrderSecurity {

    private final AvailableCarOrderRepository availableCarOrderRepository;
    private final CustomCarOrderRepository customCarOrderRepository;
    private final CurrentUserService currentUserService;

    public boolean isAvailableOrderOwner(UUID orderId) {
        AvailableCarOrderEntity order = availableCarOrderRepository.findById(orderId)
                .orElse(null);

        if (order == null) {
            return false;
        }

        UUID currentUserId = currentUserService.getCurrentUser().getId();
        UUID orderClientId = order.getClient().getId();

        return orderClientId.equals(currentUserId);
    }

    public boolean isCustomOrderOwner(UUID orderId) {
        CustomCarOrderEntity order = customCarOrderRepository.findById(orderId)
                .orElse(null);

        if (order == null) {
            return false;
        }

        UUID currentUserId = currentUserService.getCurrentUser().getId();
        UUID orderClientId = order.getClient().getId();

        return orderClientId.equals(currentUserId);
    }
}