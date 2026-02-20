package com.gearup.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "bookings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {

    @Id
    private String id;

    private String userId;

    private String vehicleId;

    private String serviceCenterId;

    private LocalDate bookingDate;

    private BookingStatus status;

    private PickupOption pickupOption;

}
