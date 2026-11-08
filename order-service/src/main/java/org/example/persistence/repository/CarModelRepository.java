package org.example.persistence.repository;

import org.example.persistence.entity.CarModelEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CarModelRepository extends JpaRepository<CarModelEntity, UUID> {
}