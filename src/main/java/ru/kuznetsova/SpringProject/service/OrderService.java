package ru.kuznetsova.SpringProject.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.kuznetsova.SpringProject.repository.OrderRepository;

@Component
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    public void placeOrder(String order) {
        orderRepository.saveOrder(order);
    }
}



