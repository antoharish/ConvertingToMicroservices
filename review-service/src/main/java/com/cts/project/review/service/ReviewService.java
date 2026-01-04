package com.cts.project.review.service;

import com.cts.project.review.client.PackageServiceClient;
import com.cts.project.review.client.UserServiceClient;
import com.cts.project.review.exception.ResourceNotFoundException;
import com.cts.project.review.model.Review;
import com.cts.project.review.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private UserServiceClient userServiceClient;

    @Autowired
    private PackageServiceClient packageServiceClient;

    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    public Optional<Review> getReviewById(int reviewID) {
        return reviewRepository.findById(reviewID);
    }

    public List<Review> getReviewsByHotelId(Long hotelId) {
        return reviewRepository.findByHotelId(hotelId);
    }

    public List<Review> getReviewsByUserId(Integer userId) {
        return reviewRepository.findByUserId(userId);
    }

    public List<Review> getReviewsWithRatingAbove(double rating) {
        return reviewRepository.findByRatingGreaterThan(rating);
    }

    public List<Review> searchReviewsByKeyword(String keyword) {
        return reviewRepository.findByCommentContaining(keyword);
    }

    public Review addReview(Review review) {
        // Validate user exists
        try {
            userServiceClient.getUserById(review.getUserId());
        } catch (Exception e) {
            throw new IllegalArgumentException("User not found with ID: " + review.getUserId());
        }

        // Validate hotel exists
        try {
            packageServiceClient.getHotelById(review.getHotelId());
        } catch (Exception e) {
            throw new IllegalArgumentException("Hotel not found with ID: " + review.getHotelId());
        }

        review.setTimestamp(new Date());
        return reviewRepository.save(review);
    }

    public Review updateReview(int reviewID, Review reviewDetails) {
        Review review = reviewRepository.findById(reviewID)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found"));
        review.setRating(reviewDetails.getRating());
        review.setComment(reviewDetails.getComment());
        review.setTimestamp(new Date());
        return reviewRepository.save(review);
    }

    public void deleteReview(int reviewID) {
        Review review = reviewRepository.findById(reviewID)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found"));
        reviewRepository.delete(review);
    }

    public Double getAverageRatingByHotelId(Long hotelId) {
        Double avg = reviewRepository.findAverageRatingByHotelId(hotelId);
        return avg != null ? avg : 0.0;
    }
}

