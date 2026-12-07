package com.cardealership.unit.domain;


import com.cardealership.domain.car.*;
import com.cardealership.domain.configuration.CarConfiguration;
import com.cardealership.domain.order.CustomCarOrder;
import com.cardealership.domain.order.CustomCarOrderStatus;
import com.cardealership.domain.user.User;
import com.cardealership.domain.user.UserRole;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CustomCarOrderTests {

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

        CarConfiguration config = new CarConfiguration(
                1L, model, new HashMap<>(), new BigDecimal("35000")
        );

        CustomCarOrder order = new CustomCarOrder(
                1L, client, manager, config,
                CustomCarOrderStatus.CREATED, LocalDateTime.now()
        );

        assertEquals(1L, order.getId());
        assertEquals(client, order.getClient());
        assertEquals(manager, order.getManager());
        assertEquals(config, order.getConfiguration());
        assertEquals(CustomCarOrderStatus.CREATED, order.getStatus());
    }

    @Test
    void setStatus() {
        CustomCarOrder order = new CustomCarOrder();

        order.setStatus(CustomCarOrderStatus.CANCELED);

        assertEquals(CustomCarOrderStatus.CANCELED, order.getStatus());
    }
}