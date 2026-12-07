package com.cardealership.persistence.service;

import lombok.RequiredArgsConstructor;
import com.cardealership.dto.ConfigurationComponentOptionCreateRequestDto;
import com.cardealership.dto.ConfigurationComponentOptionResponseDto;
import com.cardealership.mapper.ConfigurationComponentOptionMapper;
import com.cardealership.persistence.entity.ConfigurationComponentOptionEntity;
import com.cardealership.persistence.repository.ConfigurationComponentOptionRepository;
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