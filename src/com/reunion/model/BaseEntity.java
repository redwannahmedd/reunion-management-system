package com.reunion.model;

import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class BaseEntity {
    public String id;
    public String createdAt;

    public BaseEntity(String id) {
        this.id = id;
        this.createdAt = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    }

    public String getId() { return id; }
    public String getCreatedAt() { return createdAt; }
    
    @Override
    public String toString() { return id; }
}