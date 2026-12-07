package com.cardealership.domain.car;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarModel {

    private Long id;

    private String brand;
    private String modelName;

    private BodyType bodyType;
    private FuelType fuelType;
    private TransmissionType transmission;
    private DriveType driveType;

    private int horsepower;
    private double engineVolume;

    private BigDecimal basePrice;
}