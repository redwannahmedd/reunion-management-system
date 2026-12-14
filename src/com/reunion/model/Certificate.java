package com.reunion.model;

public class Certificate extends BaseEntity {
    public String recipientId, recipientType, eventType, issueDate;

    public Certificate(String id, String recipientId, String recipientType, String eventType, String issueDate) {
        super(id); 
        this.recipientId = recipientId; 
        this.recipientType = recipientType; 
        this.eventType = eventType; 
        this.issueDate = issueDate;
    }

    @Override 
    public String toString() { return recipientId + " " + eventType; }
}