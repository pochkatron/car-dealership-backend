package com.cardealership.unit.service;

import com.cardealership.domain.car.*;
import com.cardealership.service.OrderService;
import com.cardealership.service.ConfigurationService;
import com.cardealership.domain.configuration.CarConfiguration;
import com.cardealership.domain.configuration.ConfigurationComponentOption;
import com.cardealership.domain.configuration.ConfigurationComponentType;
import com.cardealership.domain.exception.DomainValidationException;
import com.cardealership.domain.exception.EntityNotFoundException;
import com.cardealership.domain.order.AvailableCarOrder;
import com.cardealership.domain.order.CustomCarOrder;
import com.cardealership.domain.user.User;
import com.cardealership.domain.user.UserRole;
import com.cardealership.repository.CarRepository;
import com.cardealership.repository.OrderRepository;
import com.cardealership.repository.UserRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTests {

    @Test
    void createAvailableCarOrder() {
        OrderRepository orderRepository = new OrderRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();
        ConfigurationService configurationService = new ConfigurationService();

        OrderService service = new OrderService(orderRepository, carRepository, userRepository, configurationService);

        userRepository.save(new User(1L, "Polina", "Bakirova", UserRole.CLIENT));
        userRepository.save(new User(2L, "Alexey", "Burov", UserRole.MANAGER));

        CarModel model = new CarModel(1L, "Audi", "A4", BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD, 190, 2.0, new BigDecimal("30000"));

        carRepository.saveCar(new Car(1L, model, "VIN-1", CarColor.BLACK,
                new BigDecimal("32000"), true, true));

        AvailableCarOrder order = service.createAvailableCarOrder(1L, 1L);

        assertNotNull(order);
        assertEquals(1L, order.getClient().getId());
        assertEquals(1L, order.getCar().getId());
        assertFalse(carRepository.findCarById(1L).orElseThrow().isAvailable());
    }

    @Test
    void createAvailableCarOrderBadClient() {
        OrderRepository orderRepository = new OrderRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();
        ConfigurationService configurationService = new ConfigurationService();

        OrderService service = new OrderService(orderRepository, carRepository, userRepository, configurationService);

        CarModel model = new CarModel(1L, "Audi", "A4", BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD, 190, 2.0, new BigDecimal("30000"));

        carRepository.saveCar(new Car(1L, model, "VIN-1", CarColor.BLACK,
                new BigDecimal("32000"), true, true));

        assertThrows(EntityNotFoundException.class,
                () -> service.createAvailableCarOrder(99L, 1L));
    }

    @Test
    void createAvailableCarOrderBadCar() {
        OrderRepository orderRepository = new OrderRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();
        ConfigurationService configurationService = new ConfigurationService();

        OrderService service = new OrderService(orderRepository, carRepository, userRepository, configurationService);

        userRepository.save(new User(1L, "Polina", "Bakirova", UserRole.CLIENT));
        userRepository.save(new User(2L, "Alexey", "Burov", UserRole.MANAGER));

        assertThrows(EntityNotFoundException.class,
                () -> service.createAvailableCarOrder(1L, 99L));
    }

    @Test
    void createAvailableCarOrderUnavailable() {
        OrderRepository orderRepository = new OrderRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();
        ConfigurationService configurationService = new ConfigurationService();

        OrderService service = new OrderService(orderRepository, carRepository, userRepository, configurationService);

        userRepository.save(new User(1L, "Polina", "Bakirova", UserRole.CLIENT));
        userRepository.save(new User(2L, "Alexey", "Burov", UserRole.MANAGER));

        CarModel model = new CarModel(1L, "Audi", "A4", BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD, 190, 2.0, new BigDecimal("30000"));

        carRepository.saveCar(new Car(1L, model, "VIN-1", CarColor.BLACK,
                new BigDecimal("32000"), false, true));

        assertThrows(DomainValidationException.class,
                () -> service.createAvailableCarOrder(1L, 1L));
    }

    @Test
    void createCustomCarOrder() {
        OrderRepository orderRepository = new OrderRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();
        ConfigurationService configurationService = new ConfigurationService();

        OrderService service = new OrderService(orderRepository, carRepository, userRepository, configurationService);

        userRepository.save(new User(1L, "Polina", "Bakirova", UserRole.CLIENT));
        userRepository.save(new User(2L, "Alexey", "Burov", UserRole.MANAGER));

        CarModel model = new CarModel(1L, "Audi", "A4", BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD, 190, 2.0, new BigDecimal("30000"));

        CarConfiguration configuration = new CarConfiguration();
        configuration.setCarModel(model);

        HashMap<ConfigurationComponentType, ConfigurationComponentOption> options = new HashMap<>();
        options.put(ConfigurationComponentType.WHEELS,
                new ConfigurationComponentOption(1L, ConfigurationComponentType.WHEELS, "wheels",
                        new BigDecimal("1000"), Set.of(1L), false));
        options.put(ConfigurationComponentType.TRANSMISSION,
                new ConfigurationComponentOption(2L, ConfigurationComponentType.TRANSMISSION, "transmission",
                        new BigDecimal("2000"), Set.of(1L), false));
        options.put(ConfigurationComponentType.STEERING,
                new ConfigurationComponentOption(3L, ConfigurationComponentType.STEERING, "steering",
                        new BigDecimal("500"), Set.of(1L), false));
        options.put(ConfigurationComponentType.INTERIOR,
                new ConfigurationComponentOption(4L, ConfigurationComponentType.INTERIOR, "interior",
                        new BigDecimal("1500"), Set.of(1L), false));
        configuration.setSelectedOptions(options);

        CustomCarOrder order = service.createCustomCarOrder(1L, configuration);

        assertNotNull(order);
        assertEquals(1L, order.getClient().getId());
        assertNotNull(order.getConfiguration().getTotalPrice());
    }

    @Test
    void createCustomCarOrderBadClient() {
        OrderRepository orderRepository = new OrderRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();
        ConfigurationService configurationService = new ConfigurationService();

        OrderService service = new OrderService(orderRepository, carRepository, userRepository, configurationService);

        CarModel model = new CarModel(1L, "Audi", "A4", BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD, 190, 2.0, new BigDecimal("30000"));

        CarConfiguration configuration = new CarConfiguration();
        configuration.setCarModel(model);
        configuration.setSelectedOptions(new HashMap<>());

        assertThrows(EntityNotFoundException.class,
                () -> service.createCustomCarOrder(99L, configuration));
    }

    @Test
    void getAvailableOrders() {
        OrderRepository orderRepository = new OrderRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();
        ConfigurationService configurationService = new ConfigurationService();

        OrderService service = new OrderService(orderRepository, carRepository, userRepository, configurationService);

        userRepository.save(new User(1L, "Polina", "Bakirova", UserRole.CLIENT));
        userRepository.save(new User(2L, "Alexey", "Burov", UserRole.MANAGER));

        CarModel model = new CarModel(1L, "Audi", "A4", BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD, 190, 2.0, new BigDecimal("30000"));

        carRepository.saveCar(new Car(1L, model, "VIN-1", CarColor.BLACK,
                new BigDecimal("32000"), true, true));

        service.createAvailableCarOrder(1L, 1L);

        List<AvailableCarOrder> orders = service.getAvailableOrders();

        assertEquals(1, orders.size());
    }

    @Test
    void getCustomOrders() {
        OrderRepository orderRepository = new OrderRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();
        ConfigurationService configurationService = new ConfigurationService();

        OrderService service = new OrderService(orderRepository, carRepository, userRepository, configurationService);

        userRepository.save(new User(1L, "Polina", "Bakirova", UserRole.CLIENT));
        userRepository.save(new User(2L, "Alexey", "Burov", UserRole.MANAGER));

        CarModel model = new CarModel(1L, "Audi", "A4", BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD, 190, 2.0, new BigDecimal("30000"));

        CarConfiguration configuration = new CarConfiguration();
        configuration.setCarModel(model);

        HashMap<ConfigurationComponentType, ConfigurationComponentOption> options = new HashMap<>();
        options.put(ConfigurationComponentType.WHEELS,
                new ConfigurationComponentOption(1L, ConfigurationComponentType.WHEELS, "wheels",
                        new BigDecimal("1000"), Set.of(1L), false));
        options.put(ConfigurationComponentType.TRANSMISSION,
                new ConfigurationComponentOption(2L, ConfigurationComponentType.TRANSMISSION, "transmission",
                        new BigDecimal("2000"), Set.of(1L), false));
        options.put(ConfigurationComponentType.STEERING,
                new ConfigurationComponentOption(3L, ConfigurationComponentType.STEERING, "steering",
                        new BigDecimal("500"), Set.of(1L), false));
        options.put(ConfigurationComponentType.INTERIOR,
                new ConfigurationComponentOption(4L, ConfigurationComponentType.INTERIOR, "interior",
                        new BigDecimal("1500"), Set.of(1L), false));
        configuration.setSelectedOptions(options);

        service.createCustomCarOrder(1L, configuration);

        List<CustomCarOrder> orders = service.getCustomOrders();

        assertEquals(1, orders.size());
    }
}