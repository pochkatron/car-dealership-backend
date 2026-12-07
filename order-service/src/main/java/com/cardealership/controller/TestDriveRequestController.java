package com.cardealership.controller;

import lombok.RequiredArgsConstructor;
import com.cardealership.dto.TestDriveRequestCreateRequestDto;
import com.cardealership.dto.TestDriveRequestResponseDto;
import com.cardealership.persistence.service.TestDriveRequestDbService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/db/test-drive-requests")
@RequiredArgsConstructor
public class TestDriveRequestController {

    private final TestDriveRequestDbService service;

    @GetMapping
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public List<TestDriveRequestResponseDto> getAllRequests() {
        return service.getAllRequests();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public TestDriveRequestResponseDto create(@RequestBody TestDriveRequestCreateRequestDto request) {
        return service.createRequest(request);
    }
}