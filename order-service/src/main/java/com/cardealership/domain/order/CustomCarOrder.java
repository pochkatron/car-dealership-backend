package com.cardealership.domain.order;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.cardealership.domain.configuration.CarConfiguration;
import com.cardealership.domain.user.User;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomCarOrder {

    private Long id;
    private User client;
    private User manager;
    private CarConfiguration configuration;
    private CustomCarOrderStatus status;
    private LocalDateTime createdAt;
}