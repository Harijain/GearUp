package com.gearup.controller;

import com.gearup.dto.CreateBookingRequest;
import com.gearup.model.Booking;
import com.gearup.response.ApiResponse;
import com.gearup.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    // CUSTOMER: Create Booking
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_CUSTOMER')")
    public ApiResponse<Void> createBooking(
            @Valid @RequestBody CreateBookingRequest request
    ) {

        bookingService.createBooking(request);

        return ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message("Booking created successfully")
                .data(null)
                .build();
    }

    // CUSTOMER: View My Bookings
    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_CUSTOMER')")
    public ApiResponse<List<Booking>> getMyBookings() {

        List<Booking> bookings = bookingService.getMyBookings();

        return ApiResponse.<List<Booking>>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message("Bookings fetched successfully")
                .data(bookings)
                .build();
    }

    // CUSTOMER: Cancel Booking
    @PutMapping("/{id}/cancel")
    @PreAuthorize("hasAuthority('ROLE_CUSTOMER')")
    public ApiResponse<Void> cancelBooking(@PathVariable String id) {

        bookingService.cancelBooking(id);

        return ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message("Booking cancelled successfully")
                .data(null)
                .build();
    }

    // SERVICE_CENTER: Confirm Booking
    @PutMapping("/{id}/confirm")
    @PreAuthorize("hasAuthority('ROLE_SERVICE_CENTER')")
    public ApiResponse<Void> confirmBooking(@PathVariable String id) {

        bookingService.confirmBooking(id);

        return ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message("Booking confirmed successfully")
                .data(null)
                .build();
    }

    // SERVICE_CENTER: Complete Booking
    @PutMapping("/{id}/complete")
    @PreAuthorize("hasAuthority('ROLE_SERVICE_CENTER')")
    public ApiResponse<Void> completeBooking(@PathVariable String id) {

        bookingService.completeBooking(id);

        return ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message("Booking completed successfully")
                .data(null)
                .build();
    }
}
