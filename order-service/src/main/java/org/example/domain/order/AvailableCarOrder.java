package org.example.domain.order;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.domain.car.Car;
import org.example.domain.user.User;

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