package com.gearup.service;

import com.gearup.dto.AddVehicleRequest;
import com.gearup.model.User;
import com.gearup.model.Vehicle;
import com.gearup.repository.UserRepository;
import com.gearup.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final UserRepository userRepository;

    // ---------------- ADD VEHICLE ----------------

    public void addVehicle(AddVehicleRequest request) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Vehicle vehicle = Vehicle.builder()
                .userId(user.getId())
                .type(request.getType())
                .brand(request.getBrand())
                .model(request.getModel())
                .year(request.getYear())
                .registrationNumber(request.getRegistrationNumber())
                .build();

        vehicleRepository.save(vehicle);
    }

    // ---------------- GET MY VEHICLES ----------------

    public List<Vehicle> getMyVehicles() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return vehicleRepository.findByUserId(user.getId());
    }

    // ---------------- DELETE VEHICLE ----------------

    public void deleteVehicle(String vehicleId) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        // Ownership check
        if (!vehicle.getUserId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized to delete this vehicle");
        }

        vehicleRepository.delete(vehicle);
    }
}
