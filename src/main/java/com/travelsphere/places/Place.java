package com.travelsphere.places;

public record Place(
        String id,
        String name,
        String category,
        String description,
        String location,
        String image,
        double latitude,
        double longitude,
        Double rating
) {}
