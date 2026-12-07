package com.cardealership.persistence.repository;

import com.cardealership.persistence.entity.CarEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.UUID;

public interface CarJpaRepository
        extends JpaRepository<CarEntity, UUID>, JpaSpecificationExecutor<CarEntity> {

    List<CarEntity> findByAvailableTrue();
}