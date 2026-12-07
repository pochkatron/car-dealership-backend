package com.cardealership.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ConfigurationComponentOptionCreateRequestDto {

    private String componentType;
    private String name;
    private BigDecimal priceDelta;
}