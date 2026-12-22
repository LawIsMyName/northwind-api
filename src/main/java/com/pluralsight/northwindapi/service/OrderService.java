package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {


    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

}
