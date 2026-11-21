package com.travelsphere.trips.dto;

import com.travelsphere.places.Place;

public class TripStopDto {
    private String id;
    private Place place;
    private int stopOrder;
    private String notes;
    private int visitDurationMinutes;

    public TripStopDto() {}

    public TripStopDto(String id, Place place, int stopOrder, String notes, int visitDurationMinutes) {
        this.id = id;
        this.place = place;
        this.stopOrder = stopOrder;
        this.notes = notes;
        this.visitDurationMinutes = visitDurationMinutes;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Place getPlace() { return place; }
    public void setPlace(Place place) { this.place = place; }

    public int getStopOrder() { return stopOrder; }
    public void setStopOrder(int stopOrder) { this.stopOrder = stopOrder; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public int getVisitDurationMinutes() { return visitDurationMinutes; }
    public void setVisitDurationMinutes(int visitDurationMinutes) { this.visitDurationMinutes = visitDurationMinutes; }
}
