package com.reunion.model;

public class Expense extends BaseEntity {
    public String category, description, eventId, date;
    public double amount;

    public Expense(String id, String category, String description, String eventId, String date, double amount) {
        super(id); 
        this.category = category; 
        this.description = description; 
        this.eventId = eventId; 
        this.date = date; 
        this.amount = amount;
    }

    @Override 
    public String toString() { return category + " " + description; }
}