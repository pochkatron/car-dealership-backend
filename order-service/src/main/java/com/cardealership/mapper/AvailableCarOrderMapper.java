package com.cardealership.mapper;

import com.cardealership.dto.AvailableCarOrderResponseDto;
import com.cardealership.persistence.entity.AvailableCarOrderEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AvailableCarOrderMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "clientId", source = "client.id")
    @Mapping(target = "clientName", expression = "java(entity.getClient().getFirstName() + \" \" + entity.getClient().getLastName())")
    @Mapping(target = "managerId", source = "manager.id")
    @Mapping(target = "managerName", expression = "java(entity.getManager().getFirstName() + \" \" + entity.getManager().getLastName())")
    @Mapping(target = "carId", source = "car.id")
    @Mapping(target = "carLabel", expression = "java(entity.getCar().getBrand() + \" \" + entity.getCar().getModelName())")
    @Mapping(target = "status", expression = "java(entity.getStatus().name())")
    AvailableCarOrderResponseDto toDto(AvailableCarOrderEntity entity);
}