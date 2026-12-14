package com.reunion.model;

public class Payment extends BaseEntity {
    public String alumniId, date, method, status;
    public double amount;

    public Payment(String id, String alumniId, String date, String method, String status, double amount) {
        super(id); 
        this.alumniId = alumniId; 
        this.date = date; 
        this.method = method; 
        this.status = status; 
        this.amount = amount;
    }

    @Override 
    public String toString() { return alumniId + " " + status; }
}