package org.example2.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public void createOrder(String orderDetails) {
        System.out.println("Order created with details: " + orderDetails);
//        throw new RuntimeException("My custom exception");
    }

    public String getOrderById(Long id) {
        return "Order with ID: " + id;
    }

    public void deleteOrder(Long id) {
        System.out.println("Order with ID " + id + " deleted");
    }
}
