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
        Double rating,
        Double distanceKm
) {
    public Place(String id, String name, String category, String description, String location, String image, double latitude, double longitude, Double rating) {
        this(id, name, category, description, location, image, latitude, longitude, rating, null);
    }

    public Place withDistance(double userLat, double userLon) {
        double dist = calculateDistanceKm(userLat, userLon, this.latitude, this.longitude);
        return new Place(id, name, category, description, location, image, latitude, longitude, rating, dist);
    }

    public static double calculateDistanceKm(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Earth radius in km
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return Math.round((R * c) * 10.0) / 10.0;
    }
}
