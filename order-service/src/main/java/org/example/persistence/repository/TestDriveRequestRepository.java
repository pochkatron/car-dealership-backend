package org.example.persistence.repository;

import org.example.persistence.entity.TestDriveRequestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TestDriveRequestRepository extends JpaRepository<TestDriveRequestEntity, UUID> {
}