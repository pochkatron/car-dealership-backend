package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.AvailableCarOrderCreateRequestDto;
import org.example.dto.AvailableCarOrderResponseDto;
import org.example.persistence.service.AvailableCarOrderDbService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/db/available-orders")
@RequiredArgsConstructor
public class AvailableCarOrderController {

    private final AvailableCarOrderDbService service;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'ADMIN')")
    public List<AvailableCarOrderResponseDto> getAllOrders() {
        return service.getAllOrders();
    }

    @GetMapping("/{orderId}")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN') or @orderSecurity.isAvailableOrderOwner(#orderId)")
    public AvailableCarOrderResponseDto getOrderById(@PathVariable UUID orderId) {
        return service.getOrderById(orderId);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public AvailableCarOrderResponseDto create(@RequestBody AvailableCarOrderCreateRequestDto request) {
        return service.createOrder(request);
    }

    @PatchMapping("/{orderId}/cancel")
    @PreAuthorize("hasRole('ADMIN') or @orderSecurity.isAvailableOrderOwner(#orderId)")
    public AvailableCarOrderResponseDto cancel(@PathVariable UUID orderId) {
        return service.cancelOrder(orderId);
    }

    @PatchMapping("/{orderId}/paid")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public AvailableCarOrderResponseDto markAsPaid(@PathVariable UUID orderId) {
        return service.markAsPaid(orderId);
    }
}
