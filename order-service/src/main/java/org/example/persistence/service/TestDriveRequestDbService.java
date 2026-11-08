package org.example.persistence.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.TestDriveRequestCreateRequestDto;
import org.example.dto.TestDriveRequestResponseDto;
import org.example.mapper.TestDriveRequestMapper;
import org.example.persistence.entity.CarEntity;
import org.example.persistence.entity.TestDriveRequestEntity;
import org.example.persistence.entity.UserEntity;
import org.example.persistence.repository.CarJpaRepository;
import org.example.persistence.repository.TestDriveRequestRepository;
import org.example.persistence.repository.UserRepository;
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