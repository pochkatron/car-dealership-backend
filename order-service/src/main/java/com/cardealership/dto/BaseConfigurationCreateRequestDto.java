package com.cardealership.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class BaseConfigurationCreateRequestDto {

    private UUID carModelId;
    private List<UUID> optionIds;
}