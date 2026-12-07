package com.cardealership.unit.repository;

import com.cardealership.domain.car.*;
import com.cardealership.domain.configuration.CarConfiguration;
import com.cardealership.domain.order.AvailableCarOrder;
import com.cardealership.domain.order.AvailableCarOrderStatus;
import com.cardealership.domain.order.CustomCarOrder;
import com.cardealership.domain.order.CustomCarOrderStatus;
import com.cardealership.domain.user.User;
import com.cardealership.domain.user.UserRole;
import com.cardealership.repository.OrderRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderRepositoryTests {

    @Test
    void saveAvailableOrder() {
        OrderRepository repository = new OrderRepository();

        AvailableCarOrder order = availableOrder();

        AvailableCarOrder saved = repository.saveAvailableOrder(order);

        assertEquals(order, saved);
    }

    @Test
    void findAvailableOrder() {
        OrderRepository repository = new OrderRepository();

        AvailableCarOrder order = availableOrder();
        repository.saveAvailableOrder(order);

        assertTrue(repository.findAvailableOrder(1L).isPresent());
    }

    @Test
    void findAllAvailableOrders() {
        OrderRepository repository = new OrderRepository();

        repository.saveAvailableOrder(availableOrder());

        assertEquals(1, repository.findAllAvailableOrders().size());
    }

    @Test
    void saveCustomOrder() {
        OrderRepository repository = new OrderRepository();

        CustomCarOrder order = customOrder();

        CustomCarOrder saved = repository.saveCustomOrder(order);

        assertEquals(order, saved);
    }

    @Test
    void findCustomOrder() {
        OrderRepository repository = new OrderRepository();

        CustomCarOrder order = customOrder();
        repository.saveCustomOrder(order);

        assertTrue(repository.findCustomOrder(2L).isPresent());
    }

    @Test
    void findAllCustomOrders() {
        OrderRepository repository = new OrderRepository();

        repository.saveCustomOrder(customOrder());

        assertEquals(1, repository.findAllCustomOrders().size());
    }

    private AvailableCarOrder availableOrder() {
        User client = new User(1L, "Polina", "Bakirova", UserRole.CLIENT);
        User manager = new User(2L, "Alexey", "Burov", UserRole.MANAGER);

        CarModel model = new CarModel(1L, "Audi", "A4", BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD, 190, 2.0, new BigDecimal("30000"));

        Car car = new Car(1L, model, "VIN-1", CarColor.BLACK,
                new BigDecimal("32000"), true, true);

        return new AvailableCarOrder(1L, client, manager, car,
                AvailableCarOrderStatus.CREATED, LocalDateTime.now());
    }

    private CustomCarOrder customOrder() {
        User client = new User(1L, "Polina", "Bakirova", UserRole.CLIENT);
        User manager = new User(2L, "Alexey", "Burov", UserRole.MANAGER);

        CarModel model = new CarModel(1L, "Audi", "A4", BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD, 190, 2.0, new BigDecimal("30000"));

        CarConfiguration configuration = new CarConfiguration(1L, model, new HashMap<>(), new BigDecimal("35000"));

        return new CustomCarOrder(2L, client, manager, configuration,
                CustomCarOrderStatus.CREATED, LocalDateTime.now());
    }
}