package com.cardealership.storage.repository;

import com.cardealership.storage.entity.StorageCarEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface StorageCarRepository extends JpaRepository<StorageCarEntity, UUID> {

    List<StorageCarEntity> findByRemovedFalse();

    List<StorageCarEntity> findByRemovedFalseAndAvailableTrueAndQuantityGreaterThan(int quantity);
}
