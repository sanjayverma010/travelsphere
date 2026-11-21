package com.travelsphere.trips.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class CreateTripRequest {
    @NotBlank(message = "Trip name is required")
    private String name;

    private String description;
    private String startDate;
    private String endDate;
    private List<String> placeIds;

    public CreateTripRequest() {}

    public CreateTripRequest(String name, String description, String startDate, String endDate, List<String> placeIds) {
        this.name = name;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.placeIds = placeIds;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public List<String> getPlaceIds() { return placeIds; }
    public void setPlaceIds(List<String> placeIds) { this.placeIds = placeIds; }
}
