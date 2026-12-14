package com.reunion.model;

public class IDCard extends BaseEntity {
    public String participantId, cardNumber;

    public IDCard(String id, String participantId, String cardNumber) {
        super(id); 
        this.participantId = participantId; 
        this.cardNumber = cardNumber;
    }

    @Override 
    public String toString() { return participantId + " " + cardNumber; }
}