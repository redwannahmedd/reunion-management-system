package com.reunion.model;

public class Batch extends BaseEntity {
    public String name, passingYear, department, description;

    public Batch(String id, String name, String passingYear, String department, String description) {
        super(id); 
        this.name = name; 
        this.passingYear = passingYear; 
        this.department = department; 
        this.description = description;
    }

    @Override 
    public String toString() { return name + " " + department; }
}