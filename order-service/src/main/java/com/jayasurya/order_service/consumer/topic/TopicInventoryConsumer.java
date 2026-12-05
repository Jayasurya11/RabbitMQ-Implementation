package com.jayasurya.order_service.consumer.topic;

import com.jayasurya.order_service.dto.OrderEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class TopicInventoryConsumer {

    @RabbitListener(queues = "topic.inventory.queue")
    public void consume(OrderEvent event) {
        System.out.println("Topic Inventory: " + event);
    }
}