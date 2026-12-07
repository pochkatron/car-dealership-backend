package com.cardealership.persistence.repository;

import com.cardealership.persistence.entity.AvailableCarOrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AvailableCarOrderRepository extends JpaRepository<AvailableCarOrderEntity, UUID> {

    List<AvailableCarOrderEntity> findByClientId(UUID clientId);
}