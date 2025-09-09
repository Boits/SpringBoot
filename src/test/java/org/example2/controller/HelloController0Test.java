package org.example2.controller;

import org.example2.service.AppProperties;
import org.example2.service.OrderService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class HelloController0Test {

    @Mock
    private AppProperties properties; // Мок для AppProperties

    @Mock
    private OrderService orderService; // Мок для OrderService

    @InjectMocks
    private HelloController helloController; // Тестируемый класс

    @Test
    void testGetProperties() {
        // Act
        ResponseEntity<AppProperties> result = helloController.getProperties();

        // Assert
        assertEquals(properties, result.getBody()); // Проверка, что возвращается ожидаемое значение
        verify(orderService, times(1)).createOrder("details"); // Проверка, что createOrder был вызван
    }
}
