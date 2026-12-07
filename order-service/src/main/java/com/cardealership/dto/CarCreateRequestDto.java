package com.cardealership.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CarCreateRequestDto {

    private String brand;
    private String modelName;
    private String color;
    private BigDecimal price;
    private boolean available;
}