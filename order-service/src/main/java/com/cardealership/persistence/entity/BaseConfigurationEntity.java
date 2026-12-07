package com.cardealership.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "base_configurations")
public class BaseConfigurationEntity extends BaseEntity {

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "car_model_id", nullable = false)
    private CarModelEntity carModel;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "base_configuration_options",
            joinColumns = @JoinColumn(name = "base_configuration_id"),
            inverseJoinColumns = @JoinColumn(name = "option_id")
    )
    private Set<ConfigurationComponentOptionEntity> selectedOptions = new HashSet<>();

    public CarModelEntity getCarModel() {
        return carModel;
    }

    public void setCarModel(CarModelEntity carModel) {
        this.carModel = carModel;
    }

    public Set<ConfigurationComponentOptionEntity> getSelectedOptions() {
        return selectedOptions;
    }

    public void setSelectedOptions(Set<ConfigurationComponentOptionEntity> selectedOptions) {
        this.selectedOptions = selectedOptions;
    }
}