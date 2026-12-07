package com.cardealership.domain.car;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Car {

    private long id;
    private CarModel model;
    private String vin;
    private CarColor color;
    private BigDecimal price;
    private boolean available;
    private boolean availableForTestDrive;
}