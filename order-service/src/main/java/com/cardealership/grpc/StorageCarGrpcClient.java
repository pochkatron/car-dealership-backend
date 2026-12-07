package com.cardealership.grpc;

import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.cardealership.config.StorageGrpcClientProperties;
import com.cardealership.dto.AvailableStorageCarResponseDto;
import com.cardealership.exception.AvailableStorageCarNotFoundException;
import com.cardealership.exception.StorageServiceUnavailableException;
import com.cardealership.grpc.inventory.CarInventoryServiceGrpc;
import com.cardealership.grpc.inventory.GetAvailableCarByIdRequest;
import com.cardealership.grpc.inventory.GetAvailableCarsRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class StorageCarGrpcClient {

    private final CarInventoryServiceGrpc.CarInventoryServiceBlockingStub stub;
    private final StorageGrpcClientProperties properties;
    private final AvailableStorageCarGrpcMapper mapper;

    public List<AvailableStorageCarResponseDto> getAvailableCars() {
        log.info("gRPC client calling StorageService GetAvailableCars");
        try {
            var response = stubWithDeadline().getAvailableCars(GetAvailableCarsRequest.newBuilder().build());
            log.info("gRPC client received {} available cars", response.getCarsCount());
            return response.getCarsList()
                    .stream()
                    .map(mapper::toDto)
                    .toList();
        } catch (StatusRuntimeException exception) {
            throw mapException("StorageService is unavailable while loading available cars", exception);
        }
    }

    public AvailableStorageCarResponseDto getAvailableCarById(UUID id) {
        log.info("gRPC client calling StorageService GetAvailableCarById: id={}", id);
        try {
            var response = stubWithDeadline().getAvailableCarById(GetAvailableCarByIdRequest.newBuilder()
                    .setId(id.toString())
                    .build());
            log.info("gRPC client received available car: id={}", id);
            return mapper.toDto(response.getCar());
        } catch (StatusRuntimeException exception) {
            if (exception.getStatus().getCode() == Status.Code.NOT_FOUND) {
                throw new AvailableStorageCarNotFoundException("Available car not found: " + id);
            }
            throw mapException("StorageService is unavailable while loading available car: " + id, exception);
        }
    }

    private CarInventoryServiceGrpc.CarInventoryServiceBlockingStub stubWithDeadline() {
        return stub.withDeadlineAfter(properties.timeout().toMillis(), TimeUnit.MILLISECONDS);
    }

    private StorageServiceUnavailableException mapException(String message, StatusRuntimeException exception) {
        Status.Code code = exception.getStatus().getCode();
        if (code == Status.Code.UNAVAILABLE || code == Status.Code.DEADLINE_EXCEEDED) {
            log.warn("{}; status={}", message, code);
            return new StorageServiceUnavailableException(message, exception);
        }

        log.warn("{}; unexpected gRPC status={}", message, code);
        return new StorageServiceUnavailableException(message, exception);
    }
}
