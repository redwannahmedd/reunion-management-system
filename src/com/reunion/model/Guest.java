package com.reunion.model;

public class Guest extends Person {
    public String designation, eventId, inviteStatus;

    public Guest(String id, String name, String phone, String email, String designation, String eventId, String inviteStatus) {
        super(id, name, phone, email);
        this.designation = designation; 
        this.eventId = eventId; 
        this.inviteStatus = inviteStatus;
    }

    @Override 
    public String toString() { return name + " " + designation; }
}