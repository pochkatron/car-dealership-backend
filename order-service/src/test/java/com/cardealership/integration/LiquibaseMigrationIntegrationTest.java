package com.cardealership.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class LiquibaseMigrationIntegrationTest extends AbstractPostgresIntegrationTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void shouldCreateCarsTableAndInsertSeedData() {
        Integer count = jdbcTemplate.queryForObject("select count(*) from cars", Integer.class);
        assertEquals(2, count);
    }

    @Test
    void shouldCreateCarModelsTableAndInsertSeedData() {
        Integer count = jdbcTemplate.queryForObject("select count(*) from car_models", Integer.class);
        assertEquals(2, count);
    }

    @Test
    void shouldCreateOptionsTableAndInsertSeedData() {
        Integer count = jdbcTemplate.queryForObject("select count(*) from configuration_component_options", Integer.class);
        assertEquals(4, count);
    }

    @Test
    void shouldCreateBaseConfigurationsTableAndInsertSeedData() {
        Integer count = jdbcTemplate.queryForObject("select count(*) from base_configurations", Integer.class);
        assertEquals(2, count);
    }

    @Test
    void shouldCreateUsersTableAndInsertSeedData() {
        Integer count = jdbcTemplate.queryForObject("select count(*) from users", Integer.class);
        assertEquals(4, count);
    }

    @Test
    void shouldCreatePartsTableAndInsertSeedData() {
        Integer count = jdbcTemplate.queryForObject("select count(*) from parts", Integer.class);
        assertEquals(2, count);
    }

    @Test
    void shouldCreateAvailableOrdersTableAndInsertSeedData() {
        Integer count = jdbcTemplate.queryForObject("select count(*) from available_car_orders", Integer.class);
        assertEquals(1, count);
    }

    @Test
    void shouldCreateCustomOrdersTableAndInsertSeedData() {
        Integer count = jdbcTemplate.queryForObject("select count(*) from custom_car_orders", Integer.class);
        assertEquals(1, count);
    }

    @Test
    void shouldCreateTestDriveRequestsTableAndInsertSeedData() {
        Integer count = jdbcTemplate.queryForObject("select count(*) from test_drive_requests", Integer.class);
        assertEquals(1, count);
    }

    @Test
    void shouldHaveLiquibaseHistoryTable() {
        Integer count = jdbcTemplate.queryForObject("select count(*) from databasechangelog", Integer.class);
        assertTrue(count != null && count > 0);
    }
}