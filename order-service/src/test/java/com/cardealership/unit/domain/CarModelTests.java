package com.cardealership.unit.domain;


import com.cardealership.domain.car.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CarModelTests {

    @Test
    void constructor() {
        CarModel model = new CarModel(
                1L, "Audi", "A4",
                BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD,
                190, 2.0, new BigDecimal("30000")
        );

        assertEquals(1L, model.getId());
        assertEquals("Audi", model.getBrand());
        assertEquals("A4", model.getModelName());
        assertEquals(190, model.getHorsepower());
        assertEquals(2.0, model.getEngineVolume());
    }

    @Test
    void setters() {
        CarModel model = new CarModel();

        model.setId(2L);
        model.setBrand("BMW");
        model.setModelName("X5");
        model.setHorsepower(250);
        model.setEngineVolume(3.0);

        assertEquals(2L, model.getId());
        assertEquals("BMW", model.getBrand());
        assertEquals("X5", model.getModelName());
        assertEquals(250, model.getHorsepower());
        assertEquals(3.0, model.getEngineVolume());
    }
}