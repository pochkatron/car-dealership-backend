package com.cardealership.domain.order;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.cardealership.domain.car.Car;
import com.cardealership.domain.user.User;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AvailableCarOrder {

    private Long id;
    private User client;
    private User manager;
    private Car car;
    private AvailableCarOrderStatus status;
    private LocalDateTime createdAt;
}