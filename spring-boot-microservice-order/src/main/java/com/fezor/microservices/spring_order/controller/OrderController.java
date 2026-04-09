package com.fezor.microservices.spring_order.controller;

import com.fezor.microservices.spring_order.model.Orders;
import com.fezor.microservices.spring_order.service.OrderService;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final RabbitTemplate rabbitTemplate;
    private final OrderService orderService;

    public OrderController(RabbitTemplate rabbitTemplate,OrderService orderService) {
        this.rabbitTemplate = rabbitTemplate;
        this.orderService = orderService;
    }

    @Value("${broker.queue.process.name}")
    private String routingKey;


    @PostMapping
    public String createOrder(@RequestBody Orders order) {
        Orders savedOrder = orderService.saveOrder(order);
        rabbitTemplate.convertAndSend("", routingKey, savedOrder);

        return "Order saved and sent for processing " + order.getDescription();
    }

    @GetMapping
    public List<Orders> listOrders() {
        return orderService.listOrders();
    }
}
