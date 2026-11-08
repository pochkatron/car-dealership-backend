package org.example.security;

import lombok.RequiredArgsConstructor;
import org.example.persistence.entity.AvailableCarOrderEntity;
import org.example.persistence.entity.CustomCarOrderEntity;
import org.example.persistence.repository.AvailableCarOrderRepository;
import org.example.persistence.repository.CustomCarOrderRepository;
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