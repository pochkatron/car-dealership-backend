package com.cardealership.storage.integration.messaging;

import com.cardealership.storage.StorageServiceApplication;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.JwtRequestPostProcessor;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = StorageServiceApplication.class)
@AutoConfigureMockMvc
class StorageServiceIntegrationTest {

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", () -> "jdbc:postgresql://localhost:5434/storage_db");
        registry.add("spring.datasource.username", () -> "storage_user");
        registry.add("spring.datasource.password", () -> "storage_pass");
        registry.add("spring.jpa.hibernate.ddl-auto", () -> "none");
        registry.add("spring.liquibase.enabled", () -> "true");
        registry.add("spring.liquibase.change-log", () -> "classpath:db.changelog-master.yaml");
        registry.add("spring.rabbitmq.listener.simple.auto-startup", () -> "false");
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @BeforeEach
    void cleanTestData() {
        jdbcTemplate.update("delete from assembly_order_required_parts");
        jdbcTemplate.update("delete from assembly_orders");
    }

    @Test
    void migrationsCreateStorageTables() {
        Integer cars = jdbcTemplate.queryForObject("select count(*) from storage_cars", Integer.class);
        Integer parts = jdbcTemplate.queryForObject("select count(*) from storage_parts", Integer.class);
        Integer assemblyOrders = jdbcTemplate.queryForObject("select count(*) from assembly_orders", Integer.class);
        Integer processedEvents = jdbcTemplate.queryForObject("select count(*) from processed_events", Integer.class);

        assertTrue(cars >= 2);
        assertTrue(parts >= 2);
        assertEquals(0, assemblyOrders);
        assertTrue(processedEvents >= 0);
    }

    @Test
    void warehouseAdminCanCreateAssemblyOrder() throws Exception {
        String body = """
                {
                  "sourceOrderId": "12121212-1212-1212-1212-121212121212",
                  "sourceOrderType": "AVAILABLE_CAR_ORDER",
                  "carId": "11111111-1111-1111-1111-111111111111",
                  "traceId": "test-trace",
                  "requiredParts": []
                }
                """;

        mockMvc.perform(post("/api/assembly-orders")
                        .with(jwtWithRole("WAREHOUSE_ADMIN"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sourceOrderType").value("AVAILABLE_CAR_ORDER"))
                .andExpect(jsonPath("$.status").value("CREATED"))
                .andExpect(jsonPath("$.traceId").value("test-trace"));

        Integer createdForTest = jdbcTemplate.queryForObject(
                "select count(*) from assembly_orders where trace_id = 'test-trace'",
                Integer.class
        );

        assertEquals(1, createdForTest);
    }

    @Test
    void userCannotAccessInternalStorageOperations() throws Exception {
        mockMvc.perform(get("/api/storage/parts").with(jwtWithRole("USER")))
                .andExpect(status().isForbidden());
    }

    private JwtRequestPostProcessor jwtWithRole(String role) {
        return jwt()
                .jwt(token -> token
                        .subject(UUID.randomUUID().toString())
                        .claim("preferred_username", role.toLowerCase()))
                .authorities(new SimpleGrantedAuthority("ROLE_" + role));
    }
}
