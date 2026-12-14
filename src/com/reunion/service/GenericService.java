package com.reunion.service;

import com.reunion.model.BaseEntity;
import java.util.ArrayList;
import java.util.List;

public class GenericService<T extends BaseEntity> {
    protected List<T> records = new ArrayList<>();

    public void add(T record) { records.add(record); }
    
    public void update(T record) {
        for (int i = 0; i < records.size(); i++) {
            if (records.get(i).getId().equals(record.getId())) {
                records.set(i, record);
                return;
            }
        }
    }

    public void delete(String id) {
        records.removeIf(r -> r.getId().equals(id));
    }

    public T get(String id) {
        return records.stream().filter(r -> r.getId().equals(id)).findFirst().orElse(null);
    }

    public List<T> getAll() { return new ArrayList<>(records); }

    public List<T> search(String query) {
        List<T> result = new ArrayList<>();
        if (query == null || query.trim().isEmpty()) return getAll();
        String q = query.toLowerCase();
        for (T r : records) {
            if (r.getId().toLowerCase().contains(q) || r.toString().toLowerCase().contains(q)) {
                result.add(r);
            }
        }
        return result;
    }
}