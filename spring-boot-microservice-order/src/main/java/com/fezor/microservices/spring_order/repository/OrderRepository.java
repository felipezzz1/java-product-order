package com.fezor.microservices.spring_order.repository;

import com.fezor.microservices.spring_order.model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderRepository extends JpaRepository<Orders, Long> {

}
