package com.cardealership.mapper;

import com.cardealership.domain.configuration.ConfigurationComponentType;
import com.cardealership.dto.ConfigurationComponentOptionCreateRequestDto;
import com.cardealership.dto.ConfigurationComponentOptionResponseDto;
import com.cardealership.persistence.entity.ConfigurationComponentOptionEntity;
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