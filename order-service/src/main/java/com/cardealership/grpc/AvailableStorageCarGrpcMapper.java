package com.cardealership.grpc;

import com.cardealership.dto.AvailableStorageCarResponseDto;
import com.cardealership.grpc.inventory.AvailableCar;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Component
public class AvailableStorageCarGrpcMapper {

    public AvailableStorageCarResponseDto toDto(AvailableCar car) {
        return new AvailableStorageCarResponseDto(
                UUID.fromString(car.getId()),
                car.getBrand(),
                car.getModelName(),
                car.getColor(),
                car.getPrice().isBlank() ? null : new BigDecimal(car.getPrice()),
                car.getAvailable(),
                car.getQuantity()
        );
    }
}
