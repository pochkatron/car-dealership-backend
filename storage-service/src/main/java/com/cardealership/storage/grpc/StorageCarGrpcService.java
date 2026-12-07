package com.cardealership.storage.grpc;

import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.cardealership.grpc.inventory.AvailableCarResponse;
import com.cardealership.grpc.inventory.CarInventoryServiceGrpc;
import com.cardealership.grpc.inventory.GetAvailableCarByIdRequest;
import com.cardealership.grpc.inventory.GetAvailableCarsRequest;
import com.cardealership.grpc.inventory.GetAvailableCarsResponse;
import com.cardealership.storage.entity.StorageCarEntity;
import com.cardealership.storage.repository.StorageCarRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class StorageCarGrpcService extends CarInventoryServiceGrpc.CarInventoryServiceImplBase {

    private final StorageCarRepository repository;
    private final StorageCarGrpcMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public void getAvailableCars(GetAvailableCarsRequest request,
                                 StreamObserver<GetAvailableCarsResponse> responseObserver) {
        log.info("gRPC GetAvailableCars request received");

        var cars = repository.findByRemovedFalseAndAvailableTrueAndQuantityGreaterThan(0)
                .stream()
                .map(mapper::toGrpc)
                .toList();

        log.info("gRPC GetAvailableCars returned {} cars", cars.size());
        responseObserver.onNext(GetAvailableCarsResponse.newBuilder()
                .addAllCars(cars)
                .build());
        responseObserver.onCompleted();
    }

    @Override
    @Transactional(readOnly = true)
    public void getAvailableCarById(GetAvailableCarByIdRequest request,
                                    StreamObserver<AvailableCarResponse> responseObserver) {
        log.info("gRPC GetAvailableCarById request received: id={}", request.getId());

        UUID id;
        try {
            id = UUID.fromString(request.getId());
        } catch (IllegalArgumentException exception) {
            responseObserver.onError(Status.INVALID_ARGUMENT
                    .withDescription("Invalid car id")
                    .asRuntimeException());
            return;
        }

        StorageCarEntity entity = repository.findById(id)
                .filter(car -> !car.isRemoved())
                .filter(StorageCarEntity::isAvailable)
                .filter(car -> car.getQuantity() > 0)
                .orElse(null);

        if (entity == null) {
            log.info("gRPC GetAvailableCarById not found: id={}", request.getId());
            responseObserver.onError(Status.NOT_FOUND
                    .withDescription("Available car not found")
                    .asRuntimeException());
            return;
        }

        log.info("gRPC GetAvailableCarById returned car: id={}", request.getId());
        responseObserver.onNext(AvailableCarResponse.newBuilder()
                .setCar(mapper.toGrpc(entity))
                .build());
        responseObserver.onCompleted();
    }
}
