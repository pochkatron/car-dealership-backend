package org.example.persistence.repository;

import org.example.persistence.entity.PartEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PartRepository extends JpaRepository<PartEntity, UUID> {
}