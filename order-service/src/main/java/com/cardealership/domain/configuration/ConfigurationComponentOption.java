package com.cardealership.domain.configuration;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConfigurationComponentOption {

    private Long id;
    private ConfigurationComponentType componentType;
    private String name;
    private BigDecimal priceDelta;
    private Set<Long> compatibleCarModelIds;
    private boolean baseOption;
}