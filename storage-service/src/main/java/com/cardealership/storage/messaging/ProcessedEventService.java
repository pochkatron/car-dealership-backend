package com.cardealership.storage.messaging;

import lombok.RequiredArgsConstructor;
import com.cardealership.storage.entity.ProcessedEventEntity;
import com.cardealership.storage.repository.ProcessedEventRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProcessedEventService {

    private final ProcessedEventRepository repository;

    public boolean isProcessed(UUID eventId) {
        return repository.existsByEventId(eventId);
    }

    public void markProcessed(UUID eventId, String eventType) {
        ProcessedEventEntity entity = new ProcessedEventEntity();
        entity.setEventId(eventId);
        entity.setEventType(eventType);
        repository.save(entity);
    }
}
