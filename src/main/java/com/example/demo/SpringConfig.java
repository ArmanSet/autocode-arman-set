package com.example.demo;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("com.example.demo") // Указываем корневой пакет для сканирования
@PropertySource("classpath:application.properties") // Указываем путь к файлу настроек
public class SpringConfig {
}