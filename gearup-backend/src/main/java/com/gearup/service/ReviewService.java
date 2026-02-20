package com.gearup.service;

import com.gearup.dto.AddReviewRequest;
import com.gearup.model.*;
import com.gearup.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final ServiceCenterRepository serviceCenterRepository;

    // ---------------- ADD REVIEW ----------------

    public void addReview(AddReviewRequest request) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        // Ownership check
        if (!booking.getUserId().equals(user.getId())) {
            throw new RuntimeException("You cannot review someone else's booking");
        }

        // Booking must be completed
        if (booking.getStatus() != BookingStatus.COMPLETED) {
            throw new RuntimeException("Review allowed only for completed bookings");
        }

        // Check if review already exists
        reviewRepository.findByBookingId(request.getBookingId())
                .ifPresent(r -> {
                    throw new RuntimeException("Review already submitted for this booking");
                });

        Review review = Review.builder()
                .userId(user.getId())
                .serviceCenterId(booking.getServiceCenterId())
                .bookingId(booking.getId())
                .rating(request.getRating())
                .comment(request.getComment())
                .createdAt(LocalDateTime.now())
                .build();

        reviewRepository.save(review);
    }

    // ---------------- GET REVIEWS BY SERVICE CENTER ----------------

    public List<Review> getReviewsByServiceCenter(String serviceCenterId) {
        return reviewRepository.findByServiceCenterId(serviceCenterId);
    }
}
