package com.travelsphere.routing.dto;

import java.util.List;

public class RouteResult {
    private String routeId;
    private double distanceKm;
    private int estimatedMinutes;
    private String travelMode;
    private String routeDescription;
    private String navigationUrl;
    private List<String> steps;

    public RouteResult() {}

    public RouteResult(String routeId, double distanceKm, int estimatedMinutes, String travelMode, String routeDescription, String navigationUrl, List<String> steps) {
        this.routeId = routeId;
        this.distanceKm = distanceKm;
        this.estimatedMinutes = estimatedMinutes;
        this.travelMode = travelMode;
        this.routeDescription = routeDescription;
        this.navigationUrl = navigationUrl;
        this.steps = steps;
    }

    public String getRouteId() { return routeId; }
    public void setRouteId(String routeId) { this.routeId = routeId; }

    public double getDistanceKm() { return distanceKm; }
    public void setDistanceKm(double distanceKm) { this.distanceKm = distanceKm; }

    public int getEstimatedMinutes() { return estimatedMinutes; }
    public void setEstimatedMinutes(int estimatedMinutes) { this.estimatedMinutes = estimatedMinutes; }

    public String getTravelMode() { return travelMode; }
    public void setTravelMode(String travelMode) { this.travelMode = travelMode; }

    public String getRouteDescription() { return routeDescription; }
    public void setRouteDescription(String routeDescription) { this.routeDescription = routeDescription; }

    public String getNavigationUrl() { return navigationUrl; }
    public void setNavigationUrl(String navigationUrl) { this.navigationUrl = navigationUrl; }

    public List<String> getSteps() { return steps; }
    public void setSteps(List<String> steps) { this.steps = steps; }
}
