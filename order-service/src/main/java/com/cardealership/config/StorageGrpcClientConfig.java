package com.cardealership.config;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import com.cardealership.grpc.inventory.CarInventoryServiceGrpc;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(StorageGrpcClientProperties.class)
public class StorageGrpcClientConfig {

    @Bean(destroyMethod = "shutdown")
    public ManagedChannel storageGrpcChannel(StorageGrpcClientProperties properties) {
        return ManagedChannelBuilder
                .forAddress(properties.host(), properties.port())
                .usePlaintext()
                .build();
    }

    @Bean
    public CarInventoryServiceGrpc.CarInventoryServiceBlockingStub carInventoryBlockingStub(
            ManagedChannel storageGrpcChannel
    ) {
        return CarInventoryServiceGrpc.newBlockingStub(storageGrpcChannel);
    }
}
