package com.cardealership.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CarModelCreateRequestDto {

    private String brand;
    private String modelName;
    private BigDecimal basePrice;
}