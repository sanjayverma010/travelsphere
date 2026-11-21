package com.travelsphere.reviews;

import com.travelsphere.common.ResourceNotFoundException;
import com.travelsphere.places.Place;
import com.travelsphere.places.PlaceCatalog;
import com.travelsphere.reviews.dto.CreateReviewRequest;
import com.travelsphere.reviews.dto.ReviewDto;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ReviewService {

    private final Map<String, List<ReviewDto>> placeReviews = new ConcurrentHashMap<>();
    private final Map<String, ReviewDto> allReviews = new ConcurrentHashMap<>();

    public ReviewService() {
        // Seed initial sample reviews for Taj Mahal
        addReview("taj-mahal", "traveler1@example.com", "Ananya Verma",
                new CreateReviewRequest(5, "Breathtaking at sunrise!", "Seeing the marble change color at dawn was unforgettable. Highly recommended!"));
        addReview("taj-mahal", "traveler2@example.com", "Michael Scott",
                new CreateReviewRequest(5, "Incredible monument", "The symmetry and craftsmanship are beyond words. Clean premises and great guides."));
    }

    public ReviewDto addReview(String placeId, String userEmail, String userName, CreateReviewRequest request) {
        Place place = PlaceCatalog.all().stream()
                .filter(p -> p.id().equalsIgnoreCase(placeId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Place with ID " + placeId + " not found"));

        String reviewId = UUID.randomUUID().toString();
        ReviewDto review = new ReviewDto(
                reviewId,
                place.id(),
                userEmail.toLowerCase(),
                userName != null ? userName : userEmail.split("@")[0],
                request.getRating(),
                request.getTitle(),
                request.getComment(),
                Instant.now()
        );

        placeReviews.computeIfAbsent(place.id().toLowerCase(), k -> Collections.synchronizedList(new ArrayList<>())).add(review);
        allReviews.put(reviewId, review);
        return review;
    }

    public List<ReviewDto> getReviewsForPlace(String placeId) {
        List<ReviewDto> list = placeReviews.get(placeId.toLowerCase());
        return list != null ? new ArrayList<>(list) : Collections.emptyList();
    }

    public ReviewDto updateReview(String reviewId, String userEmail, CreateReviewRequest request) {
        ReviewDto review = allReviews.get(reviewId);
        if (review == null) {
            throw new ResourceNotFoundException("Review with ID " + reviewId + " not found");
        }
        review.setRating(request.getRating());
        review.setTitle(request.getTitle());
        review.setComment(request.getComment());
        return review;
    }

    public void deleteReview(String reviewId, String userEmail) {
        ReviewDto review = allReviews.remove(reviewId);
        if (review == null) {
            throw new ResourceNotFoundException("Review with ID " + reviewId + " not found");
        }
        List<ReviewDto> list = placeReviews.get(review.getPlaceId().toLowerCase());
        if (list != null) {
            list.removeIf(r -> r.getId().equals(reviewId));
        }
    }

    public int getTotalReviewsCount() {
        return allReviews.size();
    }
}
