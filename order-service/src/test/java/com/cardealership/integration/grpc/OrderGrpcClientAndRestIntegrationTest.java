package com.cardealership.integration.grpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import com.cardealership.OrderServiceApplication;
import com.cardealership.exception.StorageServiceUnavailableException;
import com.cardealership.grpc.StorageCarGrpcClient;
import com.cardealership.grpc.inventory.AvailableCar;
import com.cardealership.grpc.inventory.AvailableCarResponse;
import com.cardealership.grpc.inventory.CarInventoryServiceGrpc;
import com.cardealership.grpc.inventory.GetAvailableCarByIdRequest;
import com.cardealership.grpc.inventory.GetAvailableCarsRequest;
import com.cardealership.grpc.inventory.GetAvailableCarsResponse;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.JwtRequestPostProcessor;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import java.io.IOException;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = OrderServiceApplication.class)
@AutoConfigureMockMvc
class OrderGrpcClientAndRestIntegrationTest {

    private static final int FAKE_GRPC_PORT = 19091;
    private static final UUID CAR_ID = UUID.fromString("11111111-1111-1111-1111-111111111111");
    private static volatile FakeMode fakeMode = FakeMode.SUCCESS;
    private static Server fakeServer;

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
        registry.add("app.grpc.storage.host", () -> "localhost");
        registry.add("app.grpc.storage.port", () -> FAKE_GRPC_PORT);
        registry.add("app.grpc.storage.timeout", () -> "500ms");
    }

    @Autowired
    private StorageCarGrpcClient storageCarGrpcClient;

    @Autowired
    private MockMvc mockMvc;

    @BeforeAll
    static void startFakeGrpcServer() throws IOException {
        fakeServer = ServerBuilder.forPort(FAKE_GRPC_PORT)
                .addService(new FakeCarInventoryService())
                .build()
                .start();
    }

    @AfterAll
    static void stopFakeGrpcServer() {
        if (fakeServer != null) {
            fakeServer.shutdownNow();
        }
    }

    @BeforeEach
    void resetFakeMode() {
        fakeMode = FakeMode.SUCCESS;
    }

    @Test
    void grpcClientReceivesAvailableCars() {
        var cars = storageCarGrpcClient.getAvailableCars();

        assertEquals(1, cars.size());
        assertEquals(CAR_ID, cars.getFirst().id());
    }

    @Test
    void grpcClientMapsUnavailableToServiceUnavailableException() {
        fakeMode = FakeMode.UNAVAILABLE;

        assertThrows(StorageServiceUnavailableException.class, storageCarGrpcClient::getAvailableCars);
    }

    @Test
    void grpcClientMapsTimeoutToServiceUnavailableException() {
        fakeMode = FakeMode.DELAY;

        assertThrows(StorageServiceUnavailableException.class, storageCarGrpcClient::getAvailableCars);
    }

    @Test
    void restCarsReturnsOkForUser() throws Exception {
        mockMvc.perform(get("/api/v1/cars").with(jwtWithRole("USER")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(CAR_ID.toString()));
    }

    @Test
    void restCarsReturnsOkForManager() throws Exception {
        mockMvc.perform(get("/api/v1/cars").with(jwtWithRole("MANAGER")))
                .andExpect(status().isOk());
    }

    @Test
    void restCarsReturnsOkForAdmin() throws Exception {
        mockMvc.perform(get("/api/v1/cars").with(jwtWithRole("ADMIN")))
                .andExpect(status().isOk());
    }

    @Test
    void restCarByIdReturnsOk() throws Exception {
        mockMvc.perform(get("/api/v1/cars/{id}", CAR_ID).with(jwtWithRole("USER")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(CAR_ID.toString()));
    }

    @Test
    void restCarsReturns503WhenStorageIsUnavailable() throws Exception {
        fakeMode = FakeMode.UNAVAILABLE;

        mockMvc.perform(get("/api/v1/cars").with(jwtWithRole("USER")))
                .andExpect(status().isServiceUnavailable());
    }

    private JwtRequestPostProcessor jwtWithRole(String role) {
        return jwt()
                .jwt(token -> token
                        .subject(UUID.randomUUID().toString())
                        .claim("preferred_username", role.toLowerCase()))
                .authorities(new SimpleGrantedAuthority("ROLE_" + role));
    }

    private static AvailableCar fakeCar() {
        return AvailableCar.newBuilder()
                .setId(CAR_ID.toString())
                .setBrand("BMW")
                .setModelName("X5")
                .setColor("BLACK")
                .setPrice("60000")
                .setAvailable(true)
                .setQuantity(1)
                .build();
    }

    private enum FakeMode {
        SUCCESS,
        UNAVAILABLE,
        DELAY
    }

    private static class FakeCarInventoryService extends CarInventoryServiceGrpc.CarInventoryServiceImplBase {

        @Override
        public void getAvailableCars(GetAvailableCarsRequest request,
                                     StreamObserver<GetAvailableCarsResponse> responseObserver) {
            if (!respond(responseObserver)) {
                return;
            }

            responseObserver.onNext(GetAvailableCarsResponse.newBuilder()
                    .addCars(fakeCar())
                    .build());
            responseObserver.onCompleted();
        }

        @Override
        public void getAvailableCarById(GetAvailableCarByIdRequest request,
                                        StreamObserver<AvailableCarResponse> responseObserver) {
            if (!respond(responseObserver)) {
                return;
            }

            responseObserver.onNext(AvailableCarResponse.newBuilder()
                    .setCar(fakeCar())
                    .build());
            responseObserver.onCompleted();
        }

        private boolean respond(StreamObserver<?> responseObserver) {
            if (fakeMode == FakeMode.UNAVAILABLE) {
                responseObserver.onError(Status.UNAVAILABLE
                        .withDescription("fake storage unavailable")
                        .asRuntimeException());
                return false;
            }

            if (fakeMode == FakeMode.DELAY) {
                try {
                    Thread.sleep(1200);
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                }
            }

            return true;
        }
    }
}
