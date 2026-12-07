package com.cardealership.mapper;

import com.cardealership.dto.PartCreateRequestDto;
import com.cardealership.dto.PartResponseDto;
import com.cardealership.persistence.entity.PartEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PartMapper {

    PartResponseDto toDto(PartEntity entity);

    PartEntity toEntity(PartCreateRequestDto request);
}