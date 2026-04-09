package com.fezor.microservices.spring_order.repository;

import com.fezor.microservices.spring_order.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

}
