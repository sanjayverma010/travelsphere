package com.travelsphere.trips.dto;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class TripDto {
    private String id;
    private String userEmail;
    private String name;
    private String description;
    private String startDate;
    private String endDate;
    private double totalDistanceKm;
    private int estimatedDurationMinutes;
    private List<TripStopDto> stops = new ArrayList<>();
    private Instant createdAt;

    public TripDto() {}

    public TripDto(String id, String userEmail, String name, String description, String startDate, String endDate, double totalDistanceKm, int estimatedDurationMinutes, List<TripStopDto> stops, Instant createdAt) {
        this.id = id;
        this.userEmail = userEmail;
        this.name = name;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalDistanceKm = totalDistanceKm;
        this.estimatedDurationMinutes = estimatedDurationMinutes;
        this.stops = stops != null ? stops : new ArrayList<>();
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public double getTotalDistanceKm() { return totalDistanceKm; }
    public void setTotalDistanceKm(double totalDistanceKm) { this.totalDistanceKm = totalDistanceKm; }

    public int getEstimatedDurationMinutes() { return estimatedDurationMinutes; }
    public void setEstimatedDurationMinutes(int estimatedDurationMinutes) { this.estimatedDurationMinutes = estimatedDurationMinutes; }

    public List<TripStopDto> getStops() { return stops; }
    public void setStops(List<TripStopDto> stops) { this.stops = stops; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
