package org.example.mapper;

import org.example.dto.BaseConfigurationResponseDto;
import org.example.persistence.entity.BaseConfigurationEntity;
import org.example.persistence.entity.ConfigurationComponentOptionEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface BaseConfigurationMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "brand", source = "carModel.brand")
    @Mapping(target = "modelName", source = "carModel.modelName")
    @Mapping(target = "basePrice", source = "carModel.basePrice")
    @Mapping(target = "components", expression = "java(toComponentNames(entity.getSelectedOptions()))")
    BaseConfigurationResponseDto toDto(BaseConfigurationEntity entity);

    default List<String> toComponentNames(Set<ConfigurationComponentOptionEntity> options) {
        return options.stream()
                .map(ConfigurationComponentOptionEntity::getName)
                .toList();
    }
}