package com.cardealership.mapper;

import com.cardealership.dto.TestDriveRequestResponseDto;
import com.cardealership.persistence.entity.TestDriveRequestEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TestDriveRequestMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "clientId", source = "client.id")
    @Mapping(target = "clientName", expression = "java(entity.getClient().getFirstName() + \" \" + entity.getClient().getLastName())")
    @Mapping(target = "carId", source = "car.id")
    @Mapping(target = "carLabel", expression = "java(entity.getCar().getBrand() + \" \" + entity.getCar().getModelName())")
    @Mapping(target = "requestedAt", expression = "java(entity.getRequestedAt().toString())")
    TestDriveRequestResponseDto toDto(TestDriveRequestEntity entity);
}