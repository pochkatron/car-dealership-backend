package com.cardealership.persistence.service;

import lombok.RequiredArgsConstructor;
import com.cardealership.dto.TestDriveRequestCreateRequestDto;
import com.cardealership.dto.TestDriveRequestResponseDto;
import com.cardealership.mapper.TestDriveRequestMapper;
import com.cardealership.persistence.entity.CarEntity;
import com.cardealership.persistence.entity.TestDriveRequestEntity;
import com.cardealership.persistence.entity.UserEntity;
import com.cardealership.persistence.repository.CarJpaRepository;
import com.cardealership.persistence.repository.TestDriveRequestRepository;
import com.cardealership.persistence.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TestDriveRequestDbService {

    private final TestDriveRequestRepository repository;
    private final UserRepository userRepository;
    private final CarJpaRepository carRepository;
    private final TestDriveRequestMapper mapper;

    public List<TestDriveRequestResponseDto> getAllRequests() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public TestDriveRequestResponseDto createRequest(TestDriveRequestCreateRequestDto request) {
        UserEntity client = userRepository.findById(request.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found"));

        CarEntity car = carRepository.findById(request.getCarId())
                .orElseThrow(() -> new RuntimeException("Car not found"));

        TestDriveRequestEntity entity = new TestDriveRequestEntity();
        entity.setClient(client);
        entity.setCar(car);
        entity.setRequestedAt(OffsetDateTime.parse(request.getRequestedAt()));
        entity.setApproved(request.isApproved());

        TestDriveRequestEntity saved = repository.save(entity);
        return mapper.toDto(saved);
    }
}