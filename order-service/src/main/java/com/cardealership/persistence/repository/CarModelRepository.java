package com.cardealership.persistence.repository;

import com.cardealership.persistence.entity.CarModelEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CarModelRepository extends JpaRepository<CarModelEntity, UUID> {
}