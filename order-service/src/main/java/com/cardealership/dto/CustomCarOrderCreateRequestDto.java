package com.cardealership.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CustomCarOrderCreateRequestDto {

    private UUID managerId;
    private UUID configurationId;
    private String status;
}