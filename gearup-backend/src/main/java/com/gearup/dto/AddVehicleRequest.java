package com.gearup.dto;

import com.gearup.model.VehicleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AddVehicleRequest {

    @NotNull
    private VehicleType type;

    @NotBlank
    private String brand;

    @NotBlank
    private String model;

    private int year;

    @NotBlank
    private String registrationNumber;
}
