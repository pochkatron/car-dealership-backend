package com.cardealership.storage.repository;

import com.cardealership.storage.entity.StoragePartEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StoragePartRepository extends JpaRepository<StoragePartEntity, UUID> {

    List<StoragePartEntity> findByRemovedFalse();

    Optional<StoragePartEntity> findByStablePartIdAndRemovedFalse(UUID stablePartId);
}
