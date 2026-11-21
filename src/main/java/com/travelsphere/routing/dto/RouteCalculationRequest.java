package com.travelsphere.routing.dto;

import jakarta.validation.constraints.NotNull;

public class RouteCalculationRequest {
    @NotNull(message = "Origin latitude is required")
    private Double originLat;

    @NotNull(message = "Origin longitude is required")
    private Double originLon;

    @NotNull(message = "Destination latitude is required")
    private Double destLat;

    @NotNull(message = "Destination longitude is required")
    private Double destLon;

    private String mode = "DRIVING"; // WALKING, DRIVING, CYCLING

    public RouteCalculationRequest() {}

    public RouteCalculationRequest(Double originLat, Double originLon, Double destLat, Double destLon, String mode) {
        this.originLat = originLat;
        this.originLon = originLon;
        this.destLat = destLat;
        this.destLon = destLon;
        this.mode = mode != null ? mode : "DRIVING";
    }

    public Double getOriginLat() { return originLat; }
    public void setOriginLat(Double originLat) { this.originLat = originLat; }

    public Double getOriginLon() { return originLon; }
    public void setOriginLon(Double originLon) { this.originLon = originLon; }

    public Double getDestLat() { return destLat; }
    public void setDestLat(Double destLat) { this.destLat = destLat; }

    public Double getDestLon() { return destLon; }
    public void setDestLon(Double destLon) { this.destLon = destLon; }

    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }
}
