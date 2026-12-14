package com.reunion.model;

public class Participant extends BaseEntity {
    public String alumniId, eventId, regDate, status;

    public Participant(String id, String alumniId, String eventId, String regDate, String status) {
        super(id); 
        this.alumniId = alumniId; 
        this.eventId = eventId; 
        this.regDate = regDate; 
        this.status = status;
    }

    @Override 
    public String toString() { return alumniId + " " + status; }
}