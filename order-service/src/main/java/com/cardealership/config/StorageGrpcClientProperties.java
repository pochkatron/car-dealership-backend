package com.cardealership.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "app.grpc.storage")
public record StorageGrpcClientProperties(
        String host,
        int port,
        Duration timeout
) {
    public StorageGrpcClientProperties {
        if (host == null || host.isBlank()) {
            host = "localhost";
        }
        if (port == 0) {
            port = 9090;
        }
        if (timeout == null) {
            timeout = Duration.ofSeconds(2);
        }
    }
}
