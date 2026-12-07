package com.cardealership.persistence.repository;

import com.cardealership.persistence.entity.BaseConfigurationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface BaseConfigurationRepository
        extends JpaRepository<BaseConfigurationEntity, UUID>,
        JpaSpecificationExecutor<BaseConfigurationEntity> {
}