package com.cardealership.storage.repository;

import com.cardealership.storage.entity.AssemblyOrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AssemblyOrderRepository extends JpaRepository<AssemblyOrderEntity, UUID> {

    List<AssemblyOrderEntity> findByRemovedFalse();

    Optional<AssemblyOrderEntity> findByIdAndRemovedFalse(UUID id);

    Optional<AssemblyOrderEntity> findBySourceOrderIdAndSourceOrderTypeAndRemovedFalse(UUID sourceOrderId,
                                                                                       String sourceOrderType);
}
