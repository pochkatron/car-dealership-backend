package com.cardealership.persistence.specification;

import com.cardealership.persistence.entity.BaseConfigurationEntity;
import com.cardealership.persistence.entity.CarModelEntity;
import com.cardealership.persistence.entity.ConfigurationComponentOptionEntity;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Join;

public final class BaseConfigurationSpecifications {

    private BaseConfigurationSpecifications() {
    }

    public static Specification<BaseConfigurationEntity> hasBrand(String brand) {
        return (root, query, cb) -> {
            Join<BaseConfigurationEntity, CarModelEntity> modelJoin = root.join("carModel");
            return cb.equal(cb.lower(modelJoin.get("brand")), brand.toLowerCase());
        };
    }

    public static Specification<BaseConfigurationEntity> hasComponentName(String componentName) {
        return (root, query, cb) -> {
            query.distinct(true);
            Join<BaseConfigurationEntity, ConfigurationComponentOptionEntity> optionJoin = root.join("selectedOptions");
            return cb.equal(cb.lower(optionJoin.get("name")), componentName.toLowerCase());
        };
    }
}