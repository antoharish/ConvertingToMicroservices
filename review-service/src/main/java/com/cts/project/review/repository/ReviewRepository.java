package com.cts.project.review.repository;

import com.cts.project.review.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Integer> {

    List<Review> findByHotelId(Long hotelId);

    List<Review> findByUserId(Integer userId);

    List<Review> findByRatingGreaterThan(double rating);

    List<Review> findByCommentContaining(String keyword);

    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.hotelId = :hotelId")
    Double findAverageRatingByHotelId(@Param("hotelId") Long hotelId);
}

