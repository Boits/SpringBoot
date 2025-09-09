package org.example2.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @InjectMocks
    private OrderService orderService; // Тестируемый класс

//    @BeforeEach
//    void setUp() {
//        MockitoAnnotations.openMocks(this); // Инициализация моков или @ExtendWith(MockitoExtension.class)
//    }

    @Test
    void testCreateOrder() {
        // Act
        orderService.createOrder("Test Order"); // Вызываем метод

        // Проверяем, что ничего не возвращается (можно добавить проверки на вывод в консоль, если нужно)
    }

    @Test
    void testGetOrderById() {
        // Arrange
        Long orderId = 1L;

        // Act
        String result = orderService.getOrderById(orderId);

        // Assert
        Assertions.assertEquals("Order with ID: " + orderId, result); // Проверка, что возвращается ожидаемое значение
    }

    @Test
    void testDeleteOrder() {
        // Act
        orderService.deleteOrder(1L); // Вызываем метод

        // Проверяем, что ничего не возвращается (аналогично, можно добавить проверки на вывод в консоль)
    }
}
