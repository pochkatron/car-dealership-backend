package com.cardealership.unit.domain;


import com.cardealership.domain.car.*;
import com.cardealership.domain.testDrive.TestDriveRequest;
import com.cardealership.domain.user.User;
import com.cardealership.domain.user.UserRole;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class TestDriveRequestTests {

    @Test
    void constructor() {
        User user = new User(1L, "Polina", "Bakirova", UserRole.CLIENT);

        CarModel model = new CarModel(
                1L, "Audi", "A4",
                BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD,
                190, 2.0, new BigDecimal("30000")
        );

        Car car = new Car(
                1L, model, "VIN-1", CarColor.BLACK,
                new BigDecimal("32000"), true, true
        );

        TestDriveRequest request = new TestDriveRequest(
                1L, user, car, LocalDateTime.now().plusDays(1), false
        );

        assertEquals(1L, request.getId());
        assertEquals(user, request.getClient());
        assertEquals(car, request.getCar());
        assertFalse(request.isApproved());
    }

    @Test
    void approve() {
        TestDriveRequest request = new TestDriveRequest();

        request.setApproved(true);

        assertTrue(request.isApproved());
    }
}