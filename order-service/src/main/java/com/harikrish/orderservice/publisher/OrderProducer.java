package com.harikrish.orderservice.publisher;

import com.harikrish.orderservice.dto.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderProducer.class);

    @Value("${rabbitmq.order.exchange}")
    private String exchange;

    @Value("${rabbitmq.order.routingkey}")
    private String orderRoutingKey;

    @Value("${rabbitmq.email.routingkey}")
    private String emailRoutingKey;

    private RabbitTemplate rabbitTemplate;

    public OrderProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendOrderEvent(OrderEvent orderEvent) {
        LOGGER.info(String.format("Order Message Event Sent => %s", orderEvent.toString()));
        rabbitTemplate.convertAndSend(exchange, orderRoutingKey, orderEvent);

        rabbitTemplate.convertAndSend(exchange, emailRoutingKey, orderEvent);
    }
}
