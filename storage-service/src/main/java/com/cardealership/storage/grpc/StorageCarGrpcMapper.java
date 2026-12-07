package com.cardealership.storage.grpc;

import com.cardealership.grpc.inventory.AvailableCar;
import com.cardealership.storage.entity.StorageCarEntity;
import org.springframework.stereotype.Component;

@Component
public class StorageCarGrpcMapper {

    public AvailableCar toGrpc(StorageCarEntity entity) {
        return AvailableCar.newBuilder()
                .setId(entity.getId().toString())
                .setBrand(nullToEmpty(entity.getBrand()))
                .setModelName(nullToEmpty(entity.getModelName()))
                .setColor(nullToEmpty(entity.getColor()))
                .setPrice(entity.getPrice() == null ? "" : entity.getPrice().toPlainString())
                .setAvailable(entity.isAvailable())
                .setQuantity(entity.getQuantity())
                .build();
    }

    private String nullToEmpty(String value) {
        return value == null ? "" : value;
    }
}
