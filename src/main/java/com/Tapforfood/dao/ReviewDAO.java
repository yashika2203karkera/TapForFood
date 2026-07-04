package com.Tapforfood.dao;

import java.util.List;

import com.Tapforfood.model.Review;

public interface ReviewDAO {

    List<Review> getAllReviews();

    boolean deleteReview(int reviewId);
    
    int getReviewCount();
    
    boolean addReview(Review review);
}