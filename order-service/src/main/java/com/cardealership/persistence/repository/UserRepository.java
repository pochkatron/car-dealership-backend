package com.cardealership.persistence.repository;

import com.cardealership.domain.user.UserRole;
import com.cardealership.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, UUID> {

    List<UserEntity> findByRole(UserRole role);

    Optional<UserEntity> findByKeycloakId(UUID keycloakId);
}