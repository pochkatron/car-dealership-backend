package com.cardealership.persistence.specification;

import com.cardealership.persistence.entity.CarEntity;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class CarSpecifications {

    public static Specification<CarEntity> hasBrand(String brand) {
        return (root, query, cb) ->
                cb.equal(cb.lower(root.get("brand")), brand.toLowerCase());
    }

    public static Specification<CarEntity> isAvailable(Boolean available) {
        return (root, query, cb) ->
                available == null ? null : cb.equal(root.get("available"), available);
    }

    public static Specification<CarEntity> priceBetween(BigDecimal min, BigDecimal max) {
        return (root, query, cb) -> {
            if (min != null && max != null) {
                return cb.between(root.get("price"), min, max);
            } else if (min != null) {
                return cb.greaterThanOrEqualTo(root.get("price"), min);
            } else if (max != null) {
                return cb.lessThanOrEqualTo(root.get("price"), max);
            }
            return null;
        };
    }
}