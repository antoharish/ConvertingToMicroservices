package com.cts.project.review.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "review")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ReviewID")
    private int reviewID;

    @Column(name = "hotelId", nullable = false)
    private Long hotelId; // Store as Long, not entity reference

    @Column(name = "userId", nullable = false)
    private Integer userId; // Store as Integer, not entity reference

    @Column(name = "Rating", nullable = false)
    private double rating;

    @Column(name = "Comment", nullable = false)
    private String comment;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "Timestamp", nullable = false, updatable = false)
    private Date timestamp;

    @PrePersist
    protected void onCreate() {
        timestamp = new Date();
    }
}

