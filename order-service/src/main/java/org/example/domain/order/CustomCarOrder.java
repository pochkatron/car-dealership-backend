package org.example.domain.order;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.domain.configuration.CarConfiguration;
import org.example.domain.user.User;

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