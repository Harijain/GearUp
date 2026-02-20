package com.gearup.controller;

import com.gearup.dto.AddReviewRequest;
import com.gearup.model.Review;
import com.gearup.response.ApiResponse;
import com.gearup.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    // CUSTOMER: Add review
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_CUSTOMER')")
    public ApiResponse<Void> addReview(
            @Valid @RequestBody AddReviewRequest request
    ) {

        reviewService.addReview(request);

        return ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message("Review submitted successfully")
                .data(null)
                .build();
    }

    // PUBLIC: View reviews of service center
    @GetMapping("/service-center/{id}")
    public ApiResponse<List<Review>> getReviews(
            @PathVariable String id
    ) {

        List<Review> reviews =
                reviewService.getReviewsByServiceCenter(id);

        return ApiResponse.<List<Review>>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message("Reviews fetched successfully")
                .data(reviews)
                .build();
    }
}
