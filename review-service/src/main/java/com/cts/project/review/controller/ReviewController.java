package com.cts.project.review.controller;

import com.cts.project.review.model.Review;
import com.cts.project.review.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/review")
@CrossOrigin(origins = "http://localhost:4200")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping
    public List<Review> getAllReviews() {
        return reviewService.getAllReviews();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Review> getReviewById(@PathVariable int id) {
        Optional<Review> review = reviewService.getReviewById(id);
        return review.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/hotel/{hotelId}")
    public List<Review> getReviewsByHotelId(@PathVariable Long hotelId) {
        return reviewService.getReviewsByHotelId(hotelId);
    }

    @GetMapping("/user/{userId}")
    public List<Review> getReviewsByUserId(@PathVariable Integer userId) {
        return reviewService.getReviewsByUserId(userId);
    }

    @GetMapping("/rating/above/{rating}")
    public List<Review> getReviewsWithRatingAbove(@PathVariable double rating) {
        return reviewService.getReviewsWithRatingAbove(rating);
    }

    @PostMapping("/user/postReview")
    public Review addReview(@RequestBody Review review) {
        if (review.getHotelId() == null || review.getHotelId() <= 0) {
            throw new IllegalArgumentException("Hotel ID is missing or invalid");
        }
        if (review.getUserId() == null || review.getUserId() <= 0) {
            throw new IllegalArgumentException("User ID is missing or invalid");
        }
        return reviewService.addReview(review);
    }

    @PutMapping("/user/update/{id}")
    public ResponseEntity<Review> updateReview(@PathVariable int id, @RequestBody Review reviewDetails) {
        Review updatedReview = reviewService.updateReview(id, reviewDetails);
        return ResponseEntity.ok(updatedReview);
    }

    @DeleteMapping("/user/delete/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable int id) {
        reviewService.deleteReview(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/hotel/{hotelId}/average-rating")
    public Double getAverageRating(@PathVariable Long hotelId) {
        return reviewService.getAverageRatingByHotelId(hotelId);
    }
}

