package org.example.mapper;

import org.example.domain.configuration.ConfigurationComponentType;
import org.example.dto.ConfigurationComponentOptionCreateRequestDto;
import org.example.dto.ConfigurationComponentOptionResponseDto;
import org.example.persistence.entity.ConfigurationComponentOptionEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ConfigurationComponentOptionMapper {

    @Mapping(target = "componentType", expression = "java(entity.getComponentType().name())")
    ConfigurationComponentOptionResponseDto toDto(ConfigurationComponentOptionEntity entity);

    @Mapping(target = "componentType", expression = "java(toComponentType(request.getComponentType()))")
    ConfigurationComponentOptionEntity toEntity(ConfigurationComponentOptionCreateRequestDto request);

    default ConfigurationComponentType toComponentType(String componentType) {
        return ConfigurationComponentType.valueOf(componentType);
    }
}