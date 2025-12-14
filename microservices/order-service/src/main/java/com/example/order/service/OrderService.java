package com.example.order.service;

import com.example.order.entity.Order;
import com.example.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;

    public Order createOrder(Long customerId, Double amount) {

        Order order = Order.builder()
                .customerId(customerId)
                .totalAmount(amount)
                .build();

        return repository.save(order);
    }
}
