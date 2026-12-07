package com.cardealership.storage.integration.grpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import com.cardealership.grpc.inventory.CarInventoryServiceGrpc;
import com.cardealership.grpc.inventory.GetAvailableCarByIdRequest;
import com.cardealership.grpc.inventory.GetAvailableCarsRequest;
import com.cardealership.storage.StorageServiceApplication;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = StorageServiceApplication.class)
class StorageGrpcServerIntegrationTest {

    private static final int GRPC_PORT = 19090;
    private static final UUID AVAILABLE_CAR_ID = UUID.fromString("11111111-1111-1111-1111-111111111111");
    private static final UUID UNAVAILABLE_CAR_ID = UUID.fromString("22222222-2222-2222-2222-222222222222");

    private static ManagedChannel channel;
    private static CarInventoryServiceGrpc.CarInventoryServiceBlockingStub stub;

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", () -> "jdbc:postgresql://localhost:5434/storage_db");
        registry.add("spring.datasource.username", () -> "storage_user");
        registry.add("spring.datasource.password", () -> "storage_pass");
        registry.add("spring.jpa.hibernate.ddl-auto", () -> "none");
        registry.add("spring.liquibase.enabled", () -> "true");
        registry.add("spring.liquibase.change-log", () -> "classpath:db.changelog-master.yaml");
        registry.add("spring.rabbitmq.listener.simple.auto-startup", () -> "false");
        registry.add("app.grpc.server.port", () -> GRPC_PORT);
    }

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @BeforeAll
    static void createClient() {
        channel = ManagedChannelBuilder.forAddress("localhost", GRPC_PORT)
                .usePlaintext()
                .build();
        stub = CarInventoryServiceGrpc.newBlockingStub(channel);
    }

    @AfterAll
    static void closeClient() {
        if (channel != null) {
            channel.shutdownNow();
        }
    }

    @BeforeEach
    void resetCars() {
        jdbcTemplate.update("update storage_cars set available = true, quantity = 1, removed = false where id in (?, ?)",
                AVAILABLE_CAR_ID, UNAVAILABLE_CAR_ID);
    }

    @AfterEach
    void restoreCars() {
        resetCars();
    }

    @Test
    void returnsAvailableCars() {
        var response = stub.getAvailableCars(GetAvailableCarsRequest.newBuilder().build());

        assertTrue(response.getCarsCount() >= 2);
        assertTrue(response.getCarsList().stream().allMatch(car -> car.getAvailable() && car.getQuantity() > 0));
    }

    @Test
    void doesNotReturnUnavailableCars() {
        jdbcTemplate.update("update storage_cars set available = false, quantity = 0 where id = ?", UNAVAILABLE_CAR_ID);

        var response = stub.getAvailableCars(GetAvailableCarsRequest.newBuilder().build());

        assertFalse(response.getCarsList().stream()
                .anyMatch(car -> car.getId().equals(UNAVAILABLE_CAR_ID.toString())));
    }

    @Test
    void returnsEmptyListWhenNoCarsAreAvailable() {
        jdbcTemplate.update("update storage_cars set available = false, quantity = 0");

        var response = stub.getAvailableCars(GetAvailableCarsRequest.newBuilder().build());

        assertEquals(0, response.getCarsCount());
    }

    @Test
    void returnsAvailableCarById() {
        var response = stub.getAvailableCarById(GetAvailableCarByIdRequest.newBuilder()
                .setId(AVAILABLE_CAR_ID.toString())
                .build());

        assertEquals(AVAILABLE_CAR_ID.toString(), response.getCar().getId());
        assertEquals("BMW", response.getCar().getBrand());
        assertTrue(response.getCar().getAvailable());
    }
}
