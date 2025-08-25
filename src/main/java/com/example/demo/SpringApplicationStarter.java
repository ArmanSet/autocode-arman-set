package com.example.demo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SpringApplicationStarter {

    public static void main(String[] args) {
        // 1. Создаем контекст Spring, используя ваш класс конфигурации SpringConfig.
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);

        // 2. Получаем главный бин "Application" из контекста.
        // Spring уже создал этот объект и внедрил в него все зависимости.
        Application application = context.getBean(Application.class);

        // 3. Запускаем основную логику приложения.
        application.run();

        // 4. Закрываем контекст, когда метод run() завершит работу.
        context.close();
    }
}