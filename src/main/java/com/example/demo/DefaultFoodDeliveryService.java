package com.example.demo;


import org.springframework.stereotype.Component;

@Component // Помечаем как бин Spring
public class DefaultFoodDeliveryService implements FoodDeliveryService {

    private final DataStore dataStore;

    // Внедряем зависимость DataStore через конструктор
    public DefaultFoodDeliveryService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    @Override
    public void createOrder(String orderDetails) {
        if (orderDetails == null || orderDetails.trim().isEmpty()) {
            // Простая валидация
            throw new IllegalArgumentException("Order details cannot be empty.");
        }
        Order newOrder = new Order(orderDetails);
        dataStore.saveOrder(newOrder);
        System.out.println("Service: Order created and saved with ID: " + newOrder.getId());
    }
}