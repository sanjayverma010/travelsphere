package com.travelsphere.admin.dto;

public class DashboardStatsDto {
    private int totalPlaces;
    private int totalUsers;
    private int totalTrips;
    private int totalReviews;
    private String systemHealth;
    private long uptimeSeconds;

    public DashboardStatsDto() {}

    public DashboardStatsDto(int totalPlaces, int totalUsers, int totalTrips, int totalReviews, String systemHealth, long uptimeSeconds) {
        this.totalPlaces = totalPlaces;
        this.totalUsers = totalUsers;
        this.totalTrips = totalTrips;
        this.totalReviews = totalReviews;
        this.systemHealth = systemHealth;
        this.uptimeSeconds = uptimeSeconds;
    }

    public int getTotalPlaces() { return totalPlaces; }
    public void setTotalPlaces(int totalPlaces) { this.totalPlaces = totalPlaces; }

    public int getTotalUsers() { return totalUsers; }
    public void setTotalUsers(int totalUsers) { this.totalUsers = totalUsers; }

    public int getTotalTrips() { return totalTrips; }
    public void setTotalTrips(int totalTrips) { this.totalTrips = totalTrips; }

    public int getTotalReviews() { return totalReviews; }
    public void setTotalReviews(int totalReviews) { this.totalReviews = totalReviews; }

    public String getSystemHealth() { return systemHealth; }
    public void setSystemHealth(String systemHealth) { this.systemHealth = systemHealth; }

    public long getUptimeSeconds() { return uptimeSeconds; }
    public void setUptimeSeconds(long uptimeSeconds) { this.uptimeSeconds = uptimeSeconds; }
}
