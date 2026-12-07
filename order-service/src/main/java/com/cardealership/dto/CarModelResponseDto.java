package com.cardealership.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class CarModelResponseDto {

    private UUID id;
    private String brand;
    private String modelName;
    private BigDecimal basePrice;
}