package com.cardealership.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class TestDriveRequestResponseDto {

    private UUID id;
    private UUID clientId;
    private String clientName;
    private UUID carId;
    private String carLabel;
    private String requestedAt;
    private boolean approved;
}