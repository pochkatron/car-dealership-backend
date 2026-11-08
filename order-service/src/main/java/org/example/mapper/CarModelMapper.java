package org.example.mapper;

import org.example.dto.CarModelCreateRequestDto;
import org.example.dto.CarModelResponseDto;
import org.example.persistence.entity.CarModelEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CarModelMapper {

    CarModelResponseDto toDto(CarModelEntity entity);

    CarModelEntity toEntity(CarModelCreateRequestDto request);
}