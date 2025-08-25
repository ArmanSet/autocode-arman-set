package com.example.demo;

import org.springframework.stereotype.Component;
import java.util.Scanner;

@Component // Помечаем как бин Spring
public class ConsoleView implements View {

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }

    @Override
    public String getUserInput(String prompt) {
        System.out.print(prompt + " ");
        return scanner.nextLine();
    }
}