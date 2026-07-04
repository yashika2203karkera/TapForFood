package com.Tapforfood.model;

public class Review {

    private int reviewId;
    private int userId;
    private int menuItemId;
    private int rating;
    private String comment;

    public Review() {
    }

    public Review(int reviewId, int userId, int restaurantId,
                  int rating, String comment) {

        this.reviewId = reviewId;
        this.userId = userId;
        this.menuItemId = menuItemId;
        this.rating = rating;
        this.comment = comment;
    }

    public int getReviewId() {
        return reviewId;
    }

    public void setReviewId(int reviewId) {
        this.reviewId = reviewId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getMenuItemId() {
        return menuItemId;
    }

    public void setMenuItemId(int menuItemId) {
        this.menuItemId = menuItemId;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}