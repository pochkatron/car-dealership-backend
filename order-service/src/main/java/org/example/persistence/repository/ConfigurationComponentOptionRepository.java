package org.example.persistence.repository;

import org.example.persistence.entity.ConfigurationComponentOptionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ConfigurationComponentOptionRepository extends JpaRepository<ConfigurationComponentOptionEntity, UUID> {
}