package org.example.persistence.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.BaseConfigurationCreateRequestDto;
import org.example.dto.BaseConfigurationResponseDto;
import org.example.mapper.BaseConfigurationMapper;
import org.example.persistence.entity.BaseConfigurationEntity;
import org.example.persistence.entity.CarModelEntity;
import org.example.persistence.entity.ConfigurationComponentOptionEntity;
import org.example.persistence.repository.BaseConfigurationRepository;
import org.example.persistence.repository.CarModelRepository;
import org.example.persistence.repository.ConfigurationComponentOptionRepository;
import org.example.persistence.specification.BaseConfigurationSpecifications;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class BaseConfigurationDbService {

    private final BaseConfigurationRepository repository;
    private final CarModelRepository carModelRepository;
    private final ConfigurationComponentOptionRepository optionRepository;
    private final BaseConfigurationMapper mapper;

    public List<BaseConfigurationResponseDto> getConfigurations(String brand, String componentName) {
        Specification<BaseConfigurationEntity> spec = (root, query, cb) -> cb.conjunction();

        if (brand != null && !brand.isBlank()) {
            spec = spec.and(BaseConfigurationSpecifications.hasBrand(brand));
        }

        if (componentName != null && !componentName.isBlank()) {
            spec = spec.and(BaseConfigurationSpecifications.hasComponentName(componentName));
        }

        return repository.findAll(spec)
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public BaseConfigurationResponseDto createConfiguration(BaseConfigurationCreateRequestDto request) {
        CarModelEntity carModel = carModelRepository.findById(request.getCarModelId())
                .orElseThrow(() -> new RuntimeException("Car model not found"));

        List<ConfigurationComponentOptionEntity> options = optionRepository.findAllById(request.getOptionIds());

        Set<ConfigurationComponentOptionEntity> selectedOptions = new HashSet<>(options);

        BaseConfigurationEntity entity = new BaseConfigurationEntity();
        entity.setCarModel(carModel);
        entity.setSelectedOptions(selectedOptions);

        BaseConfigurationEntity saved = repository.save(entity);
        return mapper.toDto(saved);
    }
}