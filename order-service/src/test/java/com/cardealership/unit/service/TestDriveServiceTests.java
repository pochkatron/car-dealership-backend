package com.cardealership.unit.service;

import com.cardealership.domain.car.BodyType;
import com.cardealership.service.TestDriveService;
import com.cardealership.domain.car.Car;
import com.cardealership.domain.car.CarColor;
import com.cardealership.domain.car.CarModel;
import com.cardealership.domain.car.DriveType;
import com.cardealership.domain.car.FuelType;
import com.cardealership.domain.car.TransmissionType;
import com.cardealership.domain.exception.DomainValidationException;
import com.cardealership.domain.exception.EntityNotFoundException;
import com.cardealership.domain.testDrive.TestDriveRequest;
import com.cardealership.domain.user.User;
import com.cardealership.domain.user.UserRole;
import com.cardealership.repository.CarRepository;
import com.cardealership.repository.TestDriveRequestRepository;
import com.cardealership.repository.UserRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TestDriveServiceTests {

    @Test
    void createRequest() {
        TestDriveRequestRepository testDriveRepository = new TestDriveRequestRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();

        TestDriveService service = new TestDriveService(testDriveRepository, carRepository, userRepository);

        userRepository.save(new User(1L, "Polina", "Bakirova", UserRole.CLIENT));

        CarModel model = new CarModel(
                1L, "Audi", "A4",
                BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD,
                190, 2.0, new BigDecimal("30000")
        );

        carRepository.saveCar(new Car(
                1L, model, "VIN-1", CarColor.BLACK,
                new BigDecimal("32000"), true, true
        ));

        TestDriveRequest request = service.createRequest(1L, 1L, LocalDateTime.now().plusDays(1));

        assertNotNull(request);
        assertEquals(1L, request.getClient().getId());
        assertEquals(1L, request.getCar().getId());
        assertFalse(request.isApproved());
    }

    @Test
    void createRequestBadClient() {
        TestDriveRequestRepository testDriveRepository = new TestDriveRequestRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();

        TestDriveService service = new TestDriveService(testDriveRepository, carRepository, userRepository);

        CarModel model = new CarModel(
                1L, "Audi", "A4",
                BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD,
                190, 2.0, new BigDecimal("30000")
        );

        carRepository.saveCar(new Car(
                1L, model, "VIN-1", CarColor.BLACK,
                new BigDecimal("32000"), true, true
        ));

        assertThrows(EntityNotFoundException.class,
                () -> service.createRequest(99L, 1L, LocalDateTime.now().plusDays(1)));
    }

    @Test
    void createRequestBadCar() {
        TestDriveRequestRepository testDriveRepository = new TestDriveRequestRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();

        TestDriveService service = new TestDriveService(testDriveRepository, carRepository, userRepository);

        userRepository.save(new User(1L, "Polina", "Bakirova", UserRole.CLIENT));

        assertThrows(EntityNotFoundException.class,
                () -> service.createRequest(1L, 99L, LocalDateTime.now().plusDays(1)));
    }

    @Test
    void createRequestUnavailable() {
        TestDriveRequestRepository testDriveRepository = new TestDriveRequestRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();

        TestDriveService service = new TestDriveService(testDriveRepository, carRepository, userRepository);

        userRepository.save(new User(1L, "Polina", "Bakirova", UserRole.CLIENT));

        CarModel model = new CarModel(
                1L, "Audi", "A4",
                BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD,
                190, 2.0, new BigDecimal("30000")
        );

        carRepository.saveCar(new Car(
                1L, model, "VIN-1", CarColor.BLACK,
                new BigDecimal("32000"), true, false
        ));

        assertThrows(DomainValidationException.class,
                () -> service.createRequest(1L, 1L, LocalDateTime.now().plusDays(1)));
    }

    @Test
    void getAllRequests() {
        TestDriveRequestRepository testDriveRepository = new TestDriveRequestRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();

        TestDriveService service = new TestDriveService(testDriveRepository, carRepository, userRepository);

        userRepository.save(new User(1L, "Polina", "Bakirova", UserRole.CLIENT));

        CarModel model = new CarModel(
                1L, "Audi", "A4",
                BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD,
                190, 2.0, new BigDecimal("30000")
        );

        carRepository.saveCar(new Car(
                1L, model, "VIN-1", CarColor.BLACK,
                new BigDecimal("32000"), true, true
        ));

        service.createRequest(1L, 1L, LocalDateTime.now().plusDays(1));

        List<TestDriveRequest> requests = service.getAllRequests();

        assertEquals(1, requests.size());
    }

    @Test
    void approveRequest() {
        TestDriveRequestRepository testDriveRepository = new TestDriveRequestRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();

        TestDriveService service = new TestDriveService(testDriveRepository, carRepository, userRepository);

        userRepository.save(new User(1L, "Polina", "Bakirova", UserRole.CLIENT));

        CarModel model = new CarModel(
                1L, "Audi", "A4",
                BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD,
                190, 2.0, new BigDecimal("30000")
        );

        carRepository.saveCar(new Car(
                1L, model, "VIN-1", CarColor.BLACK,
                new BigDecimal("32000"), true, true
        ));

        TestDriveRequest request = service.createRequest(1L, 1L, LocalDateTime.now().plusDays(1));

        TestDriveRequest approved = service.approveRequest(request.getId());

        assertTrue(approved.isApproved());
    }

    @Test
    void approveRequestBadId() {
        TestDriveRequestRepository testDriveRepository = new TestDriveRequestRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();

        TestDriveService service = new TestDriveService(testDriveRepository, carRepository, userRepository);

        assertThrows(EntityNotFoundException.class,
                () -> service.approveRequest(99L));
    }

    @Test
    void addCarToTestDriveList() {
        TestDriveRequestRepository testDriveRepository = new TestDriveRequestRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();

        TestDriveService service = new TestDriveService(testDriveRepository, carRepository, userRepository);

        CarModel model = new CarModel(
                1L, "Audi", "A4",
                BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD,
                190, 2.0, new BigDecimal("30000")
        );

        carRepository.saveCar(new Car(
                1L, model, "VIN-1", CarColor.BLACK,
                new BigDecimal("32000"), true, false
        ));

        Car car = service.addCarToTestDriveList(1L);

        assertTrue(car.isAvailableForTestDrive());
    }

    @Test
    void addCarToTestDriveListBadId() {
        TestDriveRequestRepository testDriveRepository = new TestDriveRequestRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();

        TestDriveService service = new TestDriveService(testDriveRepository, carRepository, userRepository);

        assertThrows(EntityNotFoundException.class,
                () -> service.addCarToTestDriveList(99L));
    }

    @Test
    void removeCarFromTestDriveList() {
        TestDriveRequestRepository testDriveRepository = new TestDriveRequestRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();

        TestDriveService service = new TestDriveService(testDriveRepository, carRepository, userRepository);

        CarModel model = new CarModel(
                1L, "Audi", "A4",
                BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD,
                190, 2.0, new BigDecimal("30000")
        );

        carRepository.saveCar(new Car(
                1L, model, "VIN-1", CarColor.BLACK,
                new BigDecimal("32000"), true, true
        ));

        Car car = service.removeCarFromTestDriveList(1L);

        assertFalse(car.isAvailableForTestDrive());
    }

    @Test
    void removeCarFromTestDriveListBadId() {
        TestDriveRequestRepository testDriveRepository = new TestDriveRequestRepository();
        CarRepository carRepository = new CarRepository();
        UserRepository userRepository = new UserRepository();

        TestDriveService service = new TestDriveService(testDriveRepository, carRepository, userRepository);

        assertThrows(EntityNotFoundException.class,
                () -> service.removeCarFromTestDriveList(99L));
    }
}