package com.cardealership.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class AvailableCarOrderCreateRequestDto {

    private UUID managerId;
    private UUID carId;
    private String status;
}