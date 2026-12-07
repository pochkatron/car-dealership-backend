package com.cardealership.domain.configuration;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.cardealership.domain.car.CarModel;

import java.math.BigDecimal;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarConfiguration {

    private Long id;
    private CarModel carModel;
    private Map<ConfigurationComponentType, ConfigurationComponentOption> selectedOptions;
    private BigDecimal totalPrice;
}