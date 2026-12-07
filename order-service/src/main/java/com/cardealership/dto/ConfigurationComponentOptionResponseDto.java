package com.cardealership.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class ConfigurationComponentOptionResponseDto {

    private UUID id;
    private String componentType;
    private String name;
    private BigDecimal priceDelta;
}