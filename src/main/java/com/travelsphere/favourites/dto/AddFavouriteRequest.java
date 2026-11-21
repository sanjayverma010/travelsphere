package com.travelsphere.favourites.dto;

import jakarta.validation.constraints.NotBlank;

public class AddFavouriteRequest {
    @NotBlank(message = "Place ID is required")
    private String placeId;

    public AddFavouriteRequest() {}

    public AddFavouriteRequest(String placeId) {
        this.placeId = placeId;
    }

    public String getPlaceId() { return placeId; }
    public void setPlaceId(String placeId) { this.placeId = placeId; }
}
