package com.gearup.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterServiceCenterRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String location;

    @NotBlank
    private String contactNumber;
}
