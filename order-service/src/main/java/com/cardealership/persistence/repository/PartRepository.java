package com.cardealership.persistence.repository;

import com.cardealership.persistence.entity.PartEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PartRepository extends JpaRepository<PartEntity, UUID> {
}