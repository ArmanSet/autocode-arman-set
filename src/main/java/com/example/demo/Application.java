package com.example.demo;


import org.springframework.stereotype.Component;

@Component // Помечаем главный класс как бин Spring
public class Application {

    private final FoodDeliveryService service;
    private final DataStore dataStore;
    private final View view;

    // Внедряем все зависимости через конструктор. Spring сам их найдет.
    public Application(FoodDeliveryService service, DataStore dataStore, View view) {
        this.service = service;
        this.dataStore = dataStore;
        this.view = view;
    }

    // Метод main() удален. Этот метод будет вызван SpringApplicationStarter.
    public void run() {
        // Первый вызов - dataStore.init(), как требует задание
        dataStore.init();

        view.showMessage("=== Welcome to Food Delivery! ===");

        while (true) {
            String choice = view.getUserInput("\nEnter 'order' to create a new order, or 'exit' to close:");
            if ("exit".equalsIgnoreCase(choice)) {
                break;
            }
            if ("order".equalsIgnoreCase(choice)) {
                String details = view.getUserInput("Enter order details (e.g., Pizza, Coke):");
                try {
                    service.createOrder(details);
                    view.showMessage("Order created successfully!");
                } catch (Exception e) {
                    view.showMessage("Error creating order: " + e.getMessage());
                }
            }
        }
        view.showMessage("Application shutting down. Goodbye!");
    }
}