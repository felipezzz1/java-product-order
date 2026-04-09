package com.fezor.microservices.spring_process.consumer;

import com.fezor.microservices.spring_process.dto.OrderDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ProcessConsumer {

    @RabbitListener(queues = "${broker.queue.process.name}")
    public void listenerProcessQueue(OrderDTO orderDTO) {
        System.out.println(orderDTO.getDescription());
    }
}
