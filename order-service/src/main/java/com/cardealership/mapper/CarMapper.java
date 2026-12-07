package com.cardealership.mapper;

import com.cardealership.dto.CarCreateRequestDto;
import com.cardealership.dto.CarResponseDto;
import com.cardealership.persistence.entity.CarEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CarMapper {

    CarResponseDto toDto(CarEntity entity);

    CarEntity toEntity(CarCreateRequestDto request);
}