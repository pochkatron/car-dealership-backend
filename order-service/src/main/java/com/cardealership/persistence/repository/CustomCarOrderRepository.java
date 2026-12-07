package com.cardealership.persistence.repository;

import com.cardealership.persistence.entity.CustomCarOrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CustomCarOrderRepository extends JpaRepository<CustomCarOrderEntity, UUID> {

    List<CustomCarOrderEntity> findByClientId(UUID clientId);
}