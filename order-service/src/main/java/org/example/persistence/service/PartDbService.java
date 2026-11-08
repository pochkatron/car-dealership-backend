package org.example.persistence.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.PartCreateRequestDto;
import org.example.dto.PartResponseDto;
import org.example.mapper.PartMapper;
import org.example.persistence.entity.PartEntity;
import org.example.persistence.repository.PartRepository;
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