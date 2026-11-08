package org.example.persistence.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.ConfigurationComponentOptionCreateRequestDto;
import org.example.dto.ConfigurationComponentOptionResponseDto;
import org.example.mapper.ConfigurationComponentOptionMapper;
import org.example.persistence.entity.ConfigurationComponentOptionEntity;
import org.example.persistence.repository.ConfigurationComponentOptionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConfigurationComponentOptionDbService {

    private final ConfigurationComponentOptionRepository repository;
    private final ConfigurationComponentOptionMapper mapper;

    public List<ConfigurationComponentOptionResponseDto> getAllOptions() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public ConfigurationComponentOptionResponseDto createOption(ConfigurationComponentOptionCreateRequestDto request) {
        ConfigurationComponentOptionEntity entity = mapper.toEntity(request);
        ConfigurationComponentOptionEntity saved = repository.save(entity);
        return mapper.toDto(saved);
    }
}