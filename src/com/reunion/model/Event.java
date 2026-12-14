package com.reunion.model;

public class Event extends BaseEntity {
    public String name, date, time, venue, description, status;
    public double fee;

    public Event(String id, String name, String date, String time, String venue, String description, String status, double fee) {
        super(id); 
        this.name = name; 
        this.date = date; 
        this.time = time; 
        this.venue = venue; 
        this.description = description; 
        this.status = status; 
        this.fee = fee;
    }

    @Override 
    public String toString() { return name + " " + venue; }
}
