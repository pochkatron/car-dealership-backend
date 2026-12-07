package com.cardealership.messaging;

import lombok.RequiredArgsConstructor;
import com.cardealership.persistence.entity.ProcessedEventEntity;
import com.cardealership.persistence.repository.ProcessedEventRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProcessedEventService {

    private final ProcessedEventRepository repository;

    public boolean isProcessed(UUID eventId) {
        return repository.existsByEventId(eventId);
    }

    public void markProcessed(UUID eventId, String source) {
        ProcessedEventEntity entity = new ProcessedEventEntity();
        entity.setEventId(eventId);
        entity.setSource(source);
        entity.setProcessedAt(Instant.now());
        repository.save(entity);
    }
}
