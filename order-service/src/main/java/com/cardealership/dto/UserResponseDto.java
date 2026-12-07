package com.cardealership.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class UserResponseDto {

    private UUID id;
    private String firstName;
    private String lastName;
    private String role;
}