package org.example.mapper;

import org.example.dto.PartCreateRequestDto;
import org.example.dto.PartResponseDto;
import org.example.persistence.entity.PartEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PartMapper {

    PartResponseDto toDto(PartEntity entity);

    PartEntity toEntity(PartCreateRequestDto request);
}