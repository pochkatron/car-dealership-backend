package com.cardealership.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class BaseConfigurationResponseDto {

    private UUID id;
    private String brand;
    private String modelName;
    private BigDecimal basePrice;
    private List<String> components;
}