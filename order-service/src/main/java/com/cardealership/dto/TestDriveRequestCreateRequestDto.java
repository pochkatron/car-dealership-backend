package com.cardealership.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class TestDriveRequestCreateRequestDto {

    private UUID clientId;
    private UUID carId;
    private String requestedAt;
    private boolean approved;
}