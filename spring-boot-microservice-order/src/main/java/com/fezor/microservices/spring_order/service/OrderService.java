package com.fezor.microservices.spring_order.service;

import com.fezor.microservices.spring_order.model.OrderItem;
import com.fezor.microservices.spring_order.model.Orders;
import com.fezor.microservices.spring_order.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Orders saveOrder(Orders order) {

        if (order.getItems() != null) {
            for (OrderItem item : order.getItems()) {
                item.setOrder(order);
            }
        }
        return orderRepository.save(order);

    }

    public List<Orders> listOrders() {
        return orderRepository.findAll();
    }

}
