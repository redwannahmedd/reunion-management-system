package com.reunion.ui;

import java.util.Map;

public interface DataAccessor<T> {
    String[] getColumns();
    Object[] toRow(T t);
    T createFromFields(Map<String, String> fields, String id);
    void updateFromFields(T t, Map<String, String> fields);
}
