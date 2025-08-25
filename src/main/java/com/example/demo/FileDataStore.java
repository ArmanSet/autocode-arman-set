package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

@Component // Помечаем как бин Spring
public class FileDataStore implements DataStore {

    private final Path storagePath;

    // Внедряем значение 'baseDirPath' из application.properties
    public FileDataStore(@Value("${baseDirPath}") String baseDirPath) {
        this.storagePath = Paths.get(baseDirPath);
    }

    @Override
    public void init() {
        try {
            if (Files.notExists(storagePath)) {
                Files.createDirectories(storagePath);
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize storage directory!", e);
        }
    }

    @Override
    public void saveOrder(Order order) {
        // Создаем файл для заказа и записываем в него информацию
        Path orderFile = storagePath.resolve("order_" + order.getId() + ".txt");
        try {
            Files.write(orderFile, order.toString().getBytes(), StandardOpenOption.CREATE_NEW);
        } catch (IOException e) {
            throw new RuntimeException("Could not save order to file!", e);
        }
    }
}