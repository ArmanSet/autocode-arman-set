package com.example.demo;

import java.time.LocalDateTime;
import java.util.UUID;

// Простой класс для представления заказа
public class Order {
    private final String id;
    private final String details;
    private final LocalDateTime timestamp;

    public Order(String details) {
        this.id = UUID.randomUUID().toString();
        this.details = details;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Order{" +
               "id='" + id + '\'' +
               ", details='" + details + '\'' +
               ", timestamp=" + timestamp +
               '}';
    }

    public String getId() {
        return id;
    }
}