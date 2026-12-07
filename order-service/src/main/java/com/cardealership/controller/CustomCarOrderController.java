package com.cardealership.controller;

import lombok.RequiredArgsConstructor;
import com.cardealership.dto.CustomCarOrderCreateRequestDto;
import com.cardealership.dto.CustomCarOrderResponseDto;
import com.cardealership.persistence.service.CustomCarOrderDbService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/db/custom-orders")
@RequiredArgsConstructor
public class CustomCarOrderController {

    private final CustomCarOrderDbService service;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'ADMIN')")
    public List<CustomCarOrderResponseDto> getAllOrders() {
        return service.getAllOrders();
    }

    @GetMapping("/{orderId}")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN') or @orderSecurity.isCustomOrderOwner(#orderId)")
    public CustomCarOrderResponseDto getOrderById(@PathVariable UUID orderId) {
        return service.getOrderById(orderId);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public CustomCarOrderResponseDto create(@RequestBody CustomCarOrderCreateRequestDto request) {
        return service.createOrder(request);
    }

    @PatchMapping("/{orderId}/cancel")
    @PreAuthorize("hasRole('ADMIN') or @orderSecurity.isCustomOrderOwner(#orderId)")
    public CustomCarOrderResponseDto cancel(@PathVariable UUID orderId) {
        return service.cancelOrder(orderId);
    }

    @PatchMapping("/{orderId}/warehouse-approve")
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public CustomCarOrderResponseDto approveByWarehouse(@PathVariable UUID orderId) {
        return service.approveByWarehouse(orderId);
    }

    @PatchMapping("/{orderId}/send-to-payment")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public CustomCarOrderResponseDto sendToPayment(@PathVariable UUID orderId) {
        return service.sendToPayment(orderId);
    }

    @PatchMapping("/{orderId}/paid")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public CustomCarOrderResponseDto markAsPaid(@PathVariable UUID orderId) {
        return service.markAsPaid(orderId);
    }

    @PatchMapping("/{orderId}/ready-for-pickup")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public CustomCarOrderResponseDto markAsReadyForPickup(@PathVariable UUID orderId) {
        return service.markAsReadyForPickup(orderId);
    }

    @PatchMapping("/{orderId}/complete")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public CustomCarOrderResponseDto complete(@PathVariable UUID orderId) {
        return service.completeOrder(orderId);
    }
}