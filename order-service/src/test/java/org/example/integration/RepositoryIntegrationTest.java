package org.example.integration;

import org.example.domain.user.UserRole;
import org.example.persistence.entity.CarEntity;
import org.example.persistence.entity.UserEntity;
import org.example.persistence.repository.BaseConfigurationRepository;
import org.example.persistence.repository.CarJpaRepository;
import org.example.persistence.repository.ConfigurationComponentOptionRepository;
import org.example.persistence.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
class RepositoryIntegrationTest extends AbstractPostgresIntegrationTest {

    @Autowired
    private CarJpaRepository carJpaRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ConfigurationComponentOptionRepository optionRepository;

    @Autowired
    private BaseConfigurationRepository baseConfigurationRepository;

    @Test
    void shouldFindAllCars() {
        List<CarEntity> cars = carJpaRepository.findAll();
        assertEquals(2, cars.size());
    }

    @Test
    void shouldFindAvailableCars() {
        List<CarEntity> cars = carJpaRepository.findByAvailableTrue();
        assertEquals(2, cars.size());
        assertFalse(cars.isEmpty());
    }

    @Test
    void shouldFindManagersByRole() {
        List<UserEntity> managers = userRepository.findByRole(UserRole.MANAGER);
        assertEquals(1, managers.size());
        assertEquals("Alexey", managers.get(0).getFirstName());
    }

    @Test
    void shouldLoadAllConfigurationOptions() {
        assertEquals(4, optionRepository.findAll().size());
    }

    @Test
    void shouldLoadAllBaseConfigurations() {
        assertEquals(2, baseConfigurationRepository.findAll().size());
    }
}