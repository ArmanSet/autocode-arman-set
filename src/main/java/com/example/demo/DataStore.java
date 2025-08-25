package com.example.demo;

public interface DataStore {
    // 1. Метод для инициализации, как требует задание
    void init();

    // 2. Метод для сохранения заказа
    void saveOrder(Order order);
}