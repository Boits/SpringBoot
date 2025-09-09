package org.example2.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


import org.example2.config.TestConfig;
import org.example2.service.AppProperties;
import org.example2.service.OrderService;
import org.example2.validation.UserValidator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;

@WebMvcTest(HelloController.class)
@ExtendWith(MockitoExtension.class)
@Import(TestConfig.class)
public class HelloController1Test {

    /**
     * @WebMvcTest(HelloController.class): Эта аннотация указывает, что тест будет фокусироваться
     * только на веб-слое, и инициализирует только контроллеры,
     * указанные в параметре (в данном случае HelloController).
     * Это помогает ускорить тесты, так как не загружается весь контекст приложения.
     * <p>
     * MockMvc: Это основной инструмент для выполнения запросов и
     * проверки ответов в тестах веб-слоя. Мы используем MockMvc
     * для выполнения HTTP запросов и проверки,
     * что контроллер возвращает правильные ответы.
     */

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AppProperties appProperties;  // Заглушка для AppProperties

    @MockBean
    private UserValidator userValidator; // Заглушка для UserValidator

    @MockBean
    private OrderService orderService; // Заглушка для OrderService

    @Test
    void testGetProperties() throws Exception {
        // Настройка поведения моков
        when(appProperties.getId()).thenReturn(1);
        when(appProperties.getName()).thenReturn("Test Application");

        // Выполнение GET-запроса и проверка результата
        mockMvc.perform(get("/properties")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()) // Проверяем, что статус ответа 200 OK
                .andExpect(jsonPath("$.id").value(1)) // Проверяем значение id
                .andExpect(jsonPath("$.name").value("Test Application")); // Проверяем значение name
    }
}

