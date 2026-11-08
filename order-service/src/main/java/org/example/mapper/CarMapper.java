package org.example.mapper;

import org.example.dto.CarCreateRequestDto;
import org.example.dto.CarResponseDto;
import org.example.persistence.entity.CarEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CarMapper {

    CarResponseDto toDto(CarEntity entity);

    CarEntity toEntity(CarCreateRequestDto request);
}