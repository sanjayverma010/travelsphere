package com.travelsphere.reviews.dto;

import java.time.Instant;

public class ReviewDto {
    private String id;
    private String placeId;
    private String userEmail;
    private String userName;
    private int rating;
    private String title;
    private String comment;
    private Instant createdAt;

    public ReviewDto() {}

    public ReviewDto(String id, String placeId, String userEmail, String userName, int rating, String title, String comment, Instant createdAt) {
        this.id = id;
        this.placeId = placeId;
        this.userEmail = userEmail;
        this.userName = userName;
        this.rating = rating;
        this.title = title;
        this.comment = comment;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPlaceId() { return placeId; }
    public void setPlaceId(String placeId) { this.placeId = placeId; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
