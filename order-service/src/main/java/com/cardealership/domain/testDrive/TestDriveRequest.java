package com.cardealership.domain.testDrive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.cardealership.domain.car.Car;
import com.cardealership.domain.user.User;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TestDriveRequest {

    private Long id;

    private User client;

    private Car car;

    private LocalDateTime requestedDate;

    private boolean approved;

}