package com.reunion.model;

public abstract class Person extends BaseEntity {
    public String name;
    public String phone;
    public String email;

    public Person(String id, String name, String phone, String email) {
        super(id);
        this.name = name;
        this.phone = phone;
        this.email = email;
    }
    
    public String getName() { return name; }
}