package com.cardealership.unit.service;

import com.cardealership.domain.car.BodyType;
import com.cardealership.domain.car.Car;
import com.cardealership.domain.car.CarColor;
import com.cardealership.domain.car.CarFilter;
import com.cardealership.domain.car.DriveType;
import com.cardealership.service.CarService;
import com.cardealership.domain.car.FuelType;
import com.cardealership.domain.car.TransmissionType;
import com.cardealership.domain.exception.EntityNotFoundException;
import com.cardealership.repository.CarRepository;
import com.cardealership.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CarServiceTests {

    private CarRepository carRepository;
    private CarService carService;

    @BeforeEach
    void setUp() {
        carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();
        DemoDataInitializer initializer = new DemoDataInitializer(carRepository, userRepository);
        initializer.init();
        carService = new CarService(carRepository);
    }

    @Test
    void getAllCars() {
        List<Car> cars = carService.getAllCars();

        assertEquals(8, cars.size());
    }

    @Test
    void getAvailableCars() {
        List<Car> cars = carService.getAvailableCars();

        assertEquals(7, cars.size());
        assertTrue(cars.stream().allMatch(Car::isAvailable));
    }

    @Test
    void getCar() {
        Car car = carService.getCar(1L);

        assertNotNull(car);
        assertEquals(1L, car.getId());
        assertEquals("Audi", car.getModel().getBrand());
        assertEquals("A3", car.getModel().getModelName());
    }

    @Test
    void getCarNotFound() {
        assertThrows(EntityNotFoundException.class, () -> carService.getCar(999L));
    }

    @Test
    void saveCar() {
        Car car = new Car(
                99L,
                carRepository.findModelById(1L).orElseThrow(),
                "VIN-TEST-099",
                CarColor.BLACK,
                new BigDecimal("27000"),
                true,
                false
        );

        Car saved = carService.saveCar(car);

        assertEquals(car, saved);
        assertEquals(car, carService.getCar(99L));
    }

    @Test
    void filterCarsEmpty() {
        CarFilter filter = new CarFilter();

        List<Car> cars = carService.filterCars(filter);

        assertEquals(8, cars.size());
    }

    @Test
    void filterCarsByBrand() {
        CarFilter filter = new CarFilter();
        filter.setBrand("Audi");

        List<Car> cars = carService.filterCars(filter);

        assertEquals(8, cars.size());
        assertTrue(cars.stream().allMatch(car -> car.getModel().getBrand().equalsIgnoreCase("Audi")));
    }

    @Test
    void filterCarsByModelName() {
        CarFilter filter = new CarFilter();
        filter.setModelName("A4");

        List<Car> cars = carService.filterCars(filter);

        assertEquals(1, cars.size());
        assertEquals("A4", cars.get(0).getModel().getModelName());
    }

    @Test
    void filterCarsByBodyType() {
        CarFilter filter = new CarFilter();
        filter.setBodyType(BodyType.SUV);

        List<Car> cars = carService.filterCars(filter);

        assertEquals(4, cars.size());
        assertTrue(cars.stream().allMatch(car -> car.getModel().getBodyType() == BodyType.SUV));
    }

    @Test
    void filterCarsByFuelType() {
        CarFilter filter = new CarFilter();
        filter.setFuelType(FuelType.DIESEL);

        List<Car> cars = carService.filterCars(filter);

        assertEquals(2, cars.size());
        assertTrue(cars.stream().allMatch(car -> car.getModel().getFuelType() == FuelType.DIESEL));
    }

    @Test
    void filterCarsByTransmission() {
        CarFilter filter = new CarFilter();
        filter.setTransmission(TransmissionType.MECHANICS);

        List<Car> cars = carService.filterCars(filter);

        assertEquals(1, cars.size());
        assertTrue(cars.stream().allMatch(car -> car.getModel().getTransmission() == TransmissionType.MECHANICS));
    }

    @Test
    void filterCarsByDriveType() {
        CarFilter filter = new CarFilter();
        filter.setDriveType(DriveType.AWD);

        List<Car> cars = carService.filterCars(filter);

        assertEquals(6, cars.size());
        assertTrue(cars.stream().allMatch(car -> car.getModel().getDriveType() == DriveType.AWD));
    }

    @Test
    void filterCarsByMinHorsepower() {
        CarFilter filter = new CarFilter();
        filter.setMinHorsepower(250);

        List<Car> cars = carService.filterCars(filter);

        assertEquals(2, cars.size());
        assertTrue(cars.stream().allMatch(car -> car.getModel().getHorsepower() >= 250));
    }

    @Test
    void filterCarsByMinEngineVolume() {
        CarFilter filter = new CarFilter();
        filter.setMinEngineVolume(2.0);

        List<Car> cars = carService.filterCars(filter);

        assertEquals(5, cars.size());
        assertTrue(cars.stream().allMatch(car -> car.getModel().getEngineVolume() >= 2.0));
    }

    @Test
    void filterCarsByMinPrice() {
        CarFilter filter = new CarFilter();
        filter.setMinPrice(new BigDecimal("50000"));

        List<Car> cars = carService.filterCars(filter);

        assertEquals(3, cars.size());
        assertTrue(cars.stream().allMatch(car -> car.getPrice().compareTo(new BigDecimal("50000")) >= 0));
    }

    @Test
    void filterCarsByMaxPrice() {
        CarFilter filter = new CarFilter();
        filter.setMaxPrice(new BigDecimal("40000"));

        List<Car> cars = carService.filterCars(filter);

        assertEquals(3, cars.size());
        assertTrue(cars.stream().allMatch(car -> car.getPrice().compareTo(new BigDecimal("40000")) <= 0));
    }

    @Test
    void filterCarsByColor() {
        CarFilter filter = new CarFilter();
        filter.setColor(CarColor.BLACK);

        List<Car> cars = carService.filterCars(filter);

        assertEquals(2, cars.size());
        assertTrue(cars.stream().allMatch(car -> car.getColor() == CarColor.BLACK));
    }

    @Test
    void filterCarsCombined() {
        CarFilter filter = new CarFilter();
        filter.setBrand("Audi");
        filter.setColor(CarColor.BLACK);
        filter.setMaxPrice(new BigDecimal("40000"));

        List<Car> cars = carService.filterCars(filter);

        assertEquals(1, cars.size());
        assertEquals(1L, cars.get(0).getId());
    }
}