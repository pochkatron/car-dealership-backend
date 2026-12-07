package com.cardealership.persistence.service;

import lombok.RequiredArgsConstructor;
import com.cardealership.dto.PartCreateRequestDto;
import com.cardealership.dto.PartResponseDto;
import com.cardealership.mapper.PartMapper;
import com.cardealership.persistence.entity.PartEntity;
import com.cardealership.persistence.repository.PartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PartDbService {

    private final PartRepository repository;
    private final PartMapper mapper;

    public List<PartResponseDto> getAllParts() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public PartResponseDto createPart(PartCreateRequestDto request) {
        PartEntity entity = mapper.toEntity(request);
        PartEntity saved = repository.save(entity);
        return mapper.toDto(saved);
    }
}