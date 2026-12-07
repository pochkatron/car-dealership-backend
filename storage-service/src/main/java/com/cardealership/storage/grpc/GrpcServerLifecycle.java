package com.cardealership.storage.grpc;

import io.grpc.BindableService;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.SmartLifecycle;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class GrpcServerLifecycle implements SmartLifecycle {

    private final List<BindableService> services;

    @Value("${app.grpc.server.port:9090}")
    private int port;

    private Server server;
    private boolean running;

    @Override
    public void start() {
        if (running) {
            return;
        }

        try {
            ServerBuilder<?> builder = ServerBuilder.forPort(port);
            services.forEach(builder::addService);
            server = builder.build().start();
            running = true;
            log.info("StorageService gRPC server started on port {}", port);
        } catch (IOException exception) {
            throw new IllegalStateException("Failed to start StorageService gRPC server", exception);
        }
    }

    @Override
    public void stop() {
        if (server != null) {
            server.shutdown();
            log.info("StorageService gRPC server stopped");
        }
        running = false;
    }

    @Override
    public boolean isRunning() {
        return running;
    }
}
