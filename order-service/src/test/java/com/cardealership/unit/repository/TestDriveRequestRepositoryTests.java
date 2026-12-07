package com.cardealership.unit.repository;


import com.cardealership.domain.car.*;
import com.cardealership.domain.testDrive.TestDriveRequest;
import com.cardealership.domain.user.User;
import com.cardealership.domain.user.UserRole;
import com.cardealership.repository.TestDriveRequestRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestDriveRequestRepositoryTests {

    @Test
    void save() {
        TestDriveRequestRepository repository = new TestDriveRequestRepository();

        TestDriveRequest request = request();

        TestDriveRequest saved = repository.save(request);

        assertEquals(request, saved);
    }

    @Test
    void findById() {
        TestDriveRequestRepository repository = new TestDriveRequestRepository();

        TestDriveRequest request = request();
        repository.save(request);

        assertTrue(repository.findById(1L).isPresent());
    }

    @Test
    void findAll() {
        TestDriveRequestRepository repository = new TestDriveRequestRepository();

        repository.save(request());

        assertEquals(1, repository.findAll().size());
    }

    @Test
    void delete() {
        TestDriveRequestRepository repository = new TestDriveRequestRepository();

        repository.save(request());
        repository.delete(1L);

        assertTrue(repository.findById(1L).isEmpty());
    }

    private TestDriveRequest request() {
        User user = new User(1L, "Polina", "Bakirova", UserRole.CLIENT);

        CarModel model = new CarModel(1L, "Audi", "A4", BodyType.SEDAN, FuelType.PETROL,
                TransmissionType.AUTOMATIC, DriveType.AWD, 190, 2.0, new BigDecimal("30000"));

        Car car = new Car(1L, model, "VIN-1", CarColor.BLACK,
                new BigDecimal("32000"), true, true);

        return new TestDriveRequest(1L, user, car, LocalDateTime.now().plusDays(1), false);
    }
}