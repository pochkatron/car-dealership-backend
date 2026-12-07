package com.cardealership.unit.service;

import com.cardealership.domain.car.BodyType;
import com.cardealership.domain.car.CarModel;
import com.cardealership.domain.car.DriveType;
import com.cardealership.domain.car.FuelType;
import com.cardealership.service.ConfigurationService;
import com.cardealership.domain.car.TransmissionType;
import com.cardealership.domain.configuration.CarConfiguration;
import com.cardealership.domain.configuration.ConfigurationComponentOption;
import com.cardealership.domain.configuration.ConfigurationComponentType;
import com.cardealership.domain.exception.DomainValidationException;
import com.cardealership.domain.exception.IncompatibleComponentException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ConfigurationServiceTests {

    private ConfigurationService service;
    private CarModel model;

    @BeforeEach
    void setUp() {
        service = new ConfigurationService();

        model = new CarModel(
                1L,
                "Audi",
                "A4",
                BodyType.SEDAN,
                FuelType.PETROL,
                TransmissionType.AUTOMATIC,
                DriveType.AWD,
                190,
                2.0,
                new BigDecimal("30000")
        );
    }

    @Test
    void calculatePrice() {
        CarConfiguration configuration = new CarConfiguration();
        configuration.setCarModel(model);

        HashMap<ConfigurationComponentType, ConfigurationComponentOption> options = new HashMap<>();
        options.put(ConfigurationComponentType.WHEELS,
                new ConfigurationComponentOption(1L, ConfigurationComponentType.WHEELS, "wheels",
                        new BigDecimal("1000"), Set.of(1L), false));
        options.put(ConfigurationComponentType.TRANSMISSION,
                new ConfigurationComponentOption(2L, ConfigurationComponentType.TRANSMISSION, "transmission",
                        new BigDecimal("2000"), Set.of(1L), false));

        configuration.setSelectedOptions(options);

        BigDecimal result = service.calculatePrice(configuration);

        assertEquals(new BigDecimal("33000"), result);
    }

    @Test
    void calculatePriceEmpty() {
        CarConfiguration configuration = new CarConfiguration();
        configuration.setCarModel(model);
        configuration.setSelectedOptions(new HashMap<>());

        assertThrows(DomainValidationException.class,
                () -> service.calculatePrice(configuration));
    }

    @Test
    void validateConfiguration() {
        CarConfiguration configuration = new CarConfiguration();
        configuration.setCarModel(model);

        HashMap<ConfigurationComponentType, ConfigurationComponentOption> options = new HashMap<>();
        options.put(ConfigurationComponentType.WHEELS,
                new ConfigurationComponentOption(1L, ConfigurationComponentType.WHEELS, "wheels",
                        new BigDecimal("1000"), Set.of(1L), false));
        options.put(ConfigurationComponentType.TRANSMISSION,
                new ConfigurationComponentOption(2L, ConfigurationComponentType.TRANSMISSION, "transmission",
                        new BigDecimal("2000"), Set.of(1L), false));
        options.put(ConfigurationComponentType.STEERING,
                new ConfigurationComponentOption(3L, ConfigurationComponentType.STEERING, "steering",
                        new BigDecimal("500"), Set.of(1L), false));
        options.put(ConfigurationComponentType.INTERIOR,
                new ConfigurationComponentOption(4L, ConfigurationComponentType.INTERIOR, "interior",
                        new BigDecimal("1500"), Set.of(1L), false));

        configuration.setSelectedOptions(options);

        assertDoesNotThrow(() -> service.validateConfiguration(configuration));
    }

    @Test
    void validateConfigurationBad() {
        CarConfiguration configuration = new CarConfiguration();
        configuration.setCarModel(model);

        HashMap<ConfigurationComponentType, ConfigurationComponentOption> options = new HashMap<>();
        options.put(ConfigurationComponentType.WHEELS,
                new ConfigurationComponentOption(1L, ConfigurationComponentType.WHEELS, "wheels",
                        new BigDecimal("1000"), Set.of(999L), false));
        options.put(ConfigurationComponentType.TRANSMISSION,
                new ConfigurationComponentOption(2L, ConfigurationComponentType.TRANSMISSION, "transmission",
                        new BigDecimal("2000"), Set.of(1L), false));
        options.put(ConfigurationComponentType.STEERING,
                new ConfigurationComponentOption(3L, ConfigurationComponentType.STEERING, "steering",
                        new BigDecimal("500"), Set.of(1L), false));
        options.put(ConfigurationComponentType.INTERIOR,
                new ConfigurationComponentOption(4L, ConfigurationComponentType.INTERIOR, "interior",
                        new BigDecimal("1500"), Set.of(1L), false));

        configuration.setSelectedOptions(options);

        assertThrows(IncompatibleComponentException.class,
                () -> service.validateConfiguration(configuration));
    }
}