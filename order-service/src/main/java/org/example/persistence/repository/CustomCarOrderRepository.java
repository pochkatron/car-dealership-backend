package org.example.persistence.repository;

import org.example.persistence.entity.CustomCarOrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CustomCarOrderRepository extends JpaRepository<CustomCarOrderEntity, UUID> {

    List<CustomCarOrderEntity> findByClientId(UUID clientId);
}