package ru.netology.springjpa;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Базовый smoke-тест: проверяет, что Spring-контекст приложения успешно поднимается.
 */
@SpringBootTest
@ActiveProfiles("test")
class SpringJpaRepositoryApplicationTests {

    @Test
    void contextLoads() {
    }
}

