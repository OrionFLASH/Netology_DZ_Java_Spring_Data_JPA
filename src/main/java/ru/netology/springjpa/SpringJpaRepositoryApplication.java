package ru.netology.springjpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Главный класс запуска приложения.
 * Поднимает Spring-контекст и включает все компоненты в пакете проекта.
 */
@SpringBootApplication
public class SpringJpaRepositoryApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringJpaRepositoryApplication.class, args);
    }
}

