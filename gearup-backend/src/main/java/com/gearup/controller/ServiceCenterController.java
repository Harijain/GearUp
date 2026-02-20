package com.gearup.controller;

import com.gearup.dto.RegisterServiceCenterRequest;
import com.gearup.model.ServiceCenter;
import com.gearup.response.ApiResponse;
import com.gearup.service.ServiceCenterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/service-centers")
@RequiredArgsConstructor
public class ServiceCenterController {

    private final ServiceCenterService serviceCenterService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_SERVICE_CENTER')")
    public ApiResponse<Void> registerCenter(
            @Valid @RequestBody RegisterServiceCenterRequest request
    ) {

        serviceCenterService.registerCenter(request);

        return ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message("Service center registered (Pending approval)")
                .data(null)
                .build();
    }

    @GetMapping("/pending")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ApiResponse<List<ServiceCenter>> getPendingCenters() {

        List<ServiceCenter> centers =
                serviceCenterService.getPendingCenters();

        return ApiResponse.<List<ServiceCenter>>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message("Pending centers fetched successfully")
                .data(centers)
                .build();
    }

    @PutMapping("/{id}/approve")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ApiResponse<Void> approveCenter(@PathVariable String id) {

        serviceCenterService.approveCenter(id);

        return ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message("Service center approved successfully")
                .data(null)
                .build();
    }

    @PutMapping("/{id}/reject")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ApiResponse<Void> rejectCenter(@PathVariable String id) {

        serviceCenterService.rejectCenter(id);

        return ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message("Service center rejected successfully")
                .data(null)
                .build();
    }

    @GetMapping("/approved")
    @PreAuthorize("hasAuthority('ROLE_CUSTOMER')")
    public ApiResponse<List<ServiceCenter>> getApprovedCenters() {

        List<ServiceCenter> centers =
                serviceCenterService.getApprovedCenters();

        return ApiResponse.<List<ServiceCenter>>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message("Approved centers fetched successfully")
                .data(centers)
                .build();
    }
}
