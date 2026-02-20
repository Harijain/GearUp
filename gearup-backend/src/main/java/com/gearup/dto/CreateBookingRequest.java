package com.gearup.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import com.gearup.model.PickupOption;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Data
public class CreateBookingRequest {

    @NotBlank
    private String vehicleId;

    @NotBlank
    private String serviceCenterId;

    @NotNull
    private LocalDate bookingDate;

    @NotNull
    private PickupOption pickupOption;
}
