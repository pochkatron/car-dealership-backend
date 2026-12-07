package com.cardealership.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CustomCarOrderResponseDto {

    private UUID id;
    private UUID clientId;
    private String clientName;
    private UUID managerId;
    private String managerName;
    private UUID configurationId;
    private String configurationLabel;
    private String status;
}