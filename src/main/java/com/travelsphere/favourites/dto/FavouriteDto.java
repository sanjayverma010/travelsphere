package com.travelsphere.favourites.dto;

import com.travelsphere.places.Place;

import java.time.Instant;

public class FavouriteDto {
    private String id;
    private String userEmail;
    private Place place;
    private Instant createdAt;

    public FavouriteDto() {}

    public FavouriteDto(String id, String userEmail, Place place, Instant createdAt) {
        this.id = id;
        this.userEmail = userEmail;
        this.place = place;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public Place getPlace() { return place; }
    public void setPlace(Place place) { this.place = place; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
