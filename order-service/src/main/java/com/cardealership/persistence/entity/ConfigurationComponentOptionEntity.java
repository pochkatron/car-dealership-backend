package com.cardealership.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import com.cardealership.domain.configuration.ConfigurationComponentType;

import java.math.BigDecimal;

@Entity
@Table(name = "configuration_component_options")
public class ConfigurationComponentOptionEntity extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "component_type", nullable = false)
    private ConfigurationComponentType componentType;

    @Column(nullable = false)
    private String name;

    @Column(name = "price_delta", nullable = false)
    private BigDecimal priceDelta;

    public ConfigurationComponentType getComponentType() {
        return componentType;
    }

    public void setComponentType(ConfigurationComponentType componentType) {
        this.componentType = componentType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPriceDelta() {
        return priceDelta;
    }

    public void setPriceDelta(BigDecimal priceDelta) {
        this.priceDelta = priceDelta;
    }
}