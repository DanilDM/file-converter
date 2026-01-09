package com.example.converter.model;

import java.util.Map;

public class DataNode {
    private final Map<String, Object> data;

    public DataNode(Map<String, Object> data) {
        this.data = data;
    }

    public Map<String, Object> getData() {
        return data;
    }
}