package com.harikrish.orderservice.controller;

import com.harikrish.orderservice.dto.Order;
import com.harikrish.orderservice.dto.OrderEvent;
import com.harikrish.orderservice.publisher.OrderProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class OrderController {

    private OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping("/orders")
    public String sendOrder(@RequestBody Order order) {

        order.setOrderId(UUID.randomUUID().toString());

        OrderEvent orderEvent = new OrderEvent();
        orderEvent.setStatus("PENDING");
        orderEvent.setMessage("Order is in Pending State");
        orderEvent.setOrder(order);

        orderProducer.sendOrderEvent(orderEvent);

        return "Order sent to RabbitMQ Successfully";
    }

}
