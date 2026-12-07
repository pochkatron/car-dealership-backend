package com.cardealership.mapper;

import com.cardealership.dto.CustomCarOrderResponseDto;
import com.cardealership.persistence.entity.CustomCarOrderEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomCarOrderMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "clientId", source = "client.id")
    @Mapping(target = "clientName", expression = "java(entity.getClient().getFirstName() + \" \" + entity.getClient().getLastName())")
    @Mapping(target = "managerId", source = "manager.id")
    @Mapping(target = "managerName", expression = "java(entity.getManager().getFirstName() + \" \" + entity.getManager().getLastName())")
    @Mapping(target = "configurationId", source = "configuration.id")
    @Mapping(target = "configurationLabel", expression = "java(entity.getConfiguration().getCarModel().getBrand() + \" \" + entity.getConfiguration().getCarModel().getModelName())")
    @Mapping(target = "status", expression = "java(entity.getStatus().name())")
    CustomCarOrderResponseDto toDto(CustomCarOrderEntity entity);
}