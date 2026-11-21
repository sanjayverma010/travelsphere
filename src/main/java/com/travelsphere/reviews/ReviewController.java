package com.travelsphere.reviews;

import com.travelsphere.auth.JwtTokenProvider;
import com.travelsphere.common.ApiResponse;
import com.travelsphere.reviews.dto.CreateReviewRequest;
import com.travelsphere.reviews.dto.ReviewDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Reviews & Ratings", description = "Endpoints for submitting and reading tourism reviews and ratings")
public class ReviewController {

    private final ReviewService reviewService;
    private final JwtTokenProvider jwtTokenProvider;

    public ReviewController(ReviewService reviewService, JwtTokenProvider jwtTokenProvider) {
        this.reviewService = reviewService;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    private String getEmailFromHeader(String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7).trim();
            if (jwtTokenProvider.validateToken(token)) {
                return jwtTokenProvider.getEmailFromToken(token);
            }
        }
        return "tourist@travelsphere.com";
    }

    @GetMapping("/api/v1/places/{placeId}/reviews")
    @Operation(summary = "Get all reviews and ratings for a destination")
    public ResponseEntity<ApiResponse<List<ReviewDto>>> getReviews(@PathVariable String placeId) {
        List<ReviewDto> reviews = reviewService.getReviewsForPlace(placeId);
        return ResponseEntity.ok(ApiResponse.success("Reviews retrieved", reviews));
    }

    @PostMapping("/api/v1/places/{placeId}/reviews")
    @Operation(summary = "Submit a review and rating (1-5 stars) for a place")
    public ResponseEntity<ApiResponse<ReviewDto>> addReview(
            @PathVariable String placeId,
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @Valid @RequestBody CreateReviewRequest request) {
        String email = getEmailFromHeader(authHeader);
        ReviewDto review = reviewService.addReview(placeId, email, "Traveler", request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Review submitted successfully", review));
    }

    @PutMapping("/api/v1/reviews/{id}")
    @Operation(summary = "Update an existing review")
    public ResponseEntity<ApiResponse<ReviewDto>> updateReview(
            @PathVariable String id,
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @Valid @RequestBody CreateReviewRequest request) {
        String email = getEmailFromHeader(authHeader);
        ReviewDto updated = reviewService.updateReview(id, email, request);
        return ResponseEntity.ok(ApiResponse.success("Review updated successfully", updated));
    }

    @DeleteMapping("/api/v1/reviews/{id}")
    @Operation(summary = "Delete a review")
    public ResponseEntity<ApiResponse<Void>> deleteReview(
            @PathVariable String id,
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        String email = getEmailFromHeader(authHeader);
        reviewService.deleteReview(id, email);
        return ResponseEntity.ok(ApiResponse.success("Review deleted successfully", null));
    }
}
