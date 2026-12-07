package com.cardealership.dto;

import lombok.Data;
import java.util.UUID;


import java.math.BigDecimal;

@Data
public class CarResponseDto {

    private UUID id;
    private String brand;
    private String modelName;
    private String color;
    private BigDecimal price;
    private boolean available;
}