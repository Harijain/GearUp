package com.gearup.service;

import com.gearup.dto.CreateBookingRequest;
import com.gearup.model.*;
import com.gearup.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final VehicleRepository vehicleRepository;
    private final ServiceCenterRepository serviceCenterRepository;

    // ---------------- CREATE BOOKING ----------------

    public void createBooking(CreateBookingRequest request) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        // Ownership check
        if (!vehicle.getUserId().equals(user.getId())) {
            throw new RuntimeException("You cannot book using another user's vehicle");
        }

        ServiceCenter center = serviceCenterRepository
                .findById(request.getServiceCenterId())
                .orElseThrow(() -> new RuntimeException("Service center not found"));

        // Approval check
        if (center.getApprovalStatus() != ApprovalStatus.APPROVED) {
            throw new RuntimeException("Service center is not approved");
        }

        Booking booking = Booking.builder()
                .userId(user.getId())
                .vehicleId(vehicle.getId())
                .serviceCenterId(center.getId())
                .bookingDate(request.getBookingDate())
                .status(BookingStatus.CREATED)
                .pickupOption(request.getPickupOption())
                .build();

        bookingRepository.save(booking);
    }

    // ---------------- VIEW MY BOOKINGS ----------------

    public List<Booking> getMyBookings() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return bookingRepository.findByUserId(user.getId());
    }

    // ---------------- CANCEL BOOKING ----------------

    public void cancelBooking(String bookingId) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        // Ownership check
        if (!booking.getUserId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized to cancel this booking");
        }

        // Status validation
        if (booking.getStatus() != BookingStatus.CREATED) {
            throw new RuntimeException("Only CREATED bookings can be cancelled");
        }

        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);
    }

    public void confirmBooking(String bookingId) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User serviceUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        ServiceCenter center = serviceCenterRepository
                .findByOwnerId(serviceUser.getId())
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Service center not found"));

        if (!booking.getServiceCenterId().equals(center.getId())) {
            throw new RuntimeException("Unauthorized to confirm this booking");
        }

        if (booking.getStatus() != BookingStatus.CREATED) {
            throw new RuntimeException("Only CREATED bookings can be confirmed");
        }

        booking.setStatus(BookingStatus.CONFIRMED);
        bookingRepository.save(booking);
    }


    public void completeBooking(String bookingId) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User serviceUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));



        ServiceCenter center = serviceCenterRepository
                .findByOwnerId(serviceUser.getId())
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Service center not found"));

        if (!booking.getServiceCenterId().equals(center.getId())) {
            throw new RuntimeException("Unauthorized to complete this booking");
        }

        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new RuntimeException("Only CONFIRMED bookings can be completed");
        }

        booking.setStatus(BookingStatus.COMPLETED);
        bookingRepository.save(booking);
    }


}
