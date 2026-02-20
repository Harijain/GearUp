package com.gearup.model;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "service_centers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceCenter {

    @Id
    private String id;

    private String ownerId; // Linked to User (ROLE_SERVICE_CENTER)

    @NotBlank
    private String name;

    @NotBlank
    private String location;

    @NotBlank
    private String contactNumber;

    private ApprovalStatus approvalStatus;
}
