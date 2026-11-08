package org.example.TestsLab1.domainTests;


import org.example.domain.car.*;
import org.example.domain.order.AvailableCarOrder;
import org.example.domain.order.AvailableCarOrderStatus;
import org.example.domain.user.User;
import org.example.domain.user.UserRole;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AvailableCarOrderTests {

    @Test
    void constructor() {
        User client = new User(1L, "Polina", "Bakirova", UserRole.CLIENT);
        User manager = new User(2L, "Alexey", "Burov", UserRole.MANAGER);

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

        AvailableCarOrder order = new AvailableCarOrder(
                1L, client, manager, car,
                AvailableCarOrderStatus.CREATED, LocalDateTime.now()
        );

        assertEquals(1L, order.getId());
        assertEquals(client, order.getClient());
        assertEquals(manager, order.getManager());
        assertEquals(car, order.getCar());
        assertEquals(AvailableCarOrderStatus.CREATED, order.getStatus());
    }

    @Test
    void setStatus() {
        AvailableCarOrder order = new AvailableCarOrder();

        order.setStatus(AvailableCarOrderStatus.CANCELED);

        assertEquals(AvailableCarOrderStatus.CANCELED, order.getStatus());
    }
}