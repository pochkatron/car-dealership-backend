package com.cardealership.domain.car;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarFilter {

    private BigDecimal minPrice;
    private BigDecimal maxPrice;

    private String brand;
    private String modelName;

    private BodyType bodyType;
    private FuelType fuelType;

    private Integer minHorsepower;
    private Integer maxHorsepower;

    private Double minEngineVolume;
    private Double maxEngineVolume;

    private TransmissionType transmission;
    private DriveType driveType;

    private CarColor color;
}