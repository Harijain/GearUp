package com.gearup.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle {

    @Id
    private String id;

    @NotNull
    private String userId;   // Owner reference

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
