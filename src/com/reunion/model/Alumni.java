package com.reunion.model;

public class Alumni extends Person {
    public String department, passingYear, address, batchId;

    public Alumni(String id, String name, String phone, String email, String department, String passingYear, String address, String batchId) {
        super(id, name, phone, email);
        this.department = department; 
        this.passingYear = passingYear; 
        this.address = address; 
        this.batchId = batchId;
    }

    @Override 
    public String toString() { return name + " " + email + " " + department; }
}