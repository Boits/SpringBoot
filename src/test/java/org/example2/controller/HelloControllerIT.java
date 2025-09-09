package org.example2.controller;

import org.example2.service.AppProperties;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
//@ActiveProfiles("test") //or server.profiles.active: test (в проперти файле)
public class HelloControllerIT {

    /**
     * @SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT):
     * Эта аннотация запускает контекст Spring Boot и настраивает встроенный веб-сервер,
     * чтобы приложение работало на случайном порту.
     * Это позволяет протестировать ваше приложение как целое, включая контекст,
     * конфигурацию и взаимодействие между компонентами.
     * <p>
     * TestRestTemplate:
     * Это удобный инструмент для выполнения HTTP запросов к вашему приложению в тестах.
     * Он позволяет выполнять запросы и получать ответы как в интеграционном тестировании.
     */

    @Autowired(required = true)
    private TestRestTemplate restTemplate;

    @Autowired
    private AppProperties appProperties; // Внедряем AppProperties для проверки значений

    @Test
    public void helloTest() {
        // Act
        ResponseEntity<AppProperties> response = restTemplate.getForEntity("/properties", AppProperties.class);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(200)); // Проверяем, что статус ответа 200 OK
        assertThat(response.getBody()).isNotNull(); // Проверяем, что тело ответа не null
        assertThat(response.getBody().getId()).isEqualTo(appProperties.getId()); // Проверяем значение id
        assertThat(response.getBody().getName()).isEqualTo(appProperties.getName()); // Проверяем значение name
    }
}
