package com.cardealership.integration.messaging;

import com.cardealership.OrderServiceApplication;
import com.cardealership.domain.order.AvailableCarOrderStatus;
import com.cardealership.persistence.service.AvailableCarOrderDbService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = OrderServiceApplication.class)
class OrderOutboxIntegrationTest {

    private static final UUID AVAILABLE_ORDER_ID = UUID.fromString("12121212-1212-1212-1212-121212121212");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", () -> "jdbc:postgresql://localhost:5433/car_db");
        registry.add("spring.datasource.username", () -> "car_user");
        registry.add("spring.datasource.password", () -> "car_pass");
        registry.add("spring.jpa.hibernate.ddl-auto", () -> "none");
        registry.add("spring.liquibase.enabled", () -> "true");
        registry.add("spring.liquibase.change-log", () -> "classpath:db.changelog-master.yaml");
        registry.add("spring.rabbitmq.listener.simple.auto-startup", () -> "false");
        registry.add("app.outbox.publisher.enabled", () -> "false");
    }

    @Autowired
    private AvailableCarOrderDbService availableCarOrderDbService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void markAsPaidStoresOutboxEventInSameDatabase() {
        jdbcTemplate.update("delete from outbox_events where aggregate_id = ?", AVAILABLE_ORDER_ID);
        jdbcTemplate.update("update available_car_orders set status = 'CREATED' where id = ?", AVAILABLE_ORDER_ID);

        availableCarOrderDbService.markAsPaid(AVAILABLE_ORDER_ID);

        String status = jdbcTemplate.queryForObject(
                "select status from available_car_orders where id = ?",
                String.class,
                AVAILABLE_ORDER_ID
        );
        Integer outboxCount = jdbcTemplate.queryForObject(
                "select count(*) from outbox_events where aggregate_id = ? and event_type = 'ORDER_SENT_FOR_APPROVAL'",
                Integer.class,
                AVAILABLE_ORDER_ID
        );
        String payload = jdbcTemplate.queryForObject(
                "select payload from outbox_events where aggregate_id = ?",
                String.class,
                AVAILABLE_ORDER_ID
        );

        assertEquals(AvailableCarOrderStatus.PAID.name(), status);
        assertEquals(1, outboxCount);
        assertTrue(payload.contains("\"orderType\":\"AVAILABLE_CAR_ORDER\""));
    }

    @AfterEach
    void restoreTestData() {
        jdbcTemplate.update(
                "delete from outbox_events where aggregate_id = ?",
                AVAILABLE_ORDER_ID
        );

        jdbcTemplate.update(
                "update available_car_orders set status = 'CREATED' where id = ?",
                AVAILABLE_ORDER_ID
        );
    }
}
