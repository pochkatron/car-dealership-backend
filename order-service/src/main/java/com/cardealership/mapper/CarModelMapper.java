package com.cardealership.mapper;

import com.cardealership.dto.CarModelCreateRequestDto;
import com.cardealership.dto.CarModelResponseDto;
import com.cardealership.persistence.entity.CarModelEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CarModelMapper {

    CarModelResponseDto toDto(CarModelEntity entity);

    CarModelEntity toEntity(CarModelCreateRequestDto request);
}