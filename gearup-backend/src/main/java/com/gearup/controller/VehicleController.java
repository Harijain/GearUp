package com.gearup.controller;

import com.gearup.dto.AddVehicleRequest;
import com.gearup.model.Vehicle;
import com.gearup.response.ApiResponse;
import com.gearup.service.VehicleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('ROLE_CUSTOMER')")
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    public ApiResponse<Void> addVehicle(
            @Valid @RequestBody AddVehicleRequest request
    ) {

        vehicleService.addVehicle(request);

        return ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message("Vehicle added successfully")
                .data(null)
                .build();
    }

    @GetMapping
    public ApiResponse<List<Vehicle>> getMyVehicles() {

        List<Vehicle> vehicles = vehicleService.getMyVehicles();

        return ApiResponse.<List<Vehicle>>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message("Vehicles fetched successfully")
                .data(vehicles)
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteVehicle(@PathVariable String id) {

        vehicleService.deleteVehicle(id);

        return ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message("Vehicle deleted successfully")
                .data(null)
                .build();
    }
}
