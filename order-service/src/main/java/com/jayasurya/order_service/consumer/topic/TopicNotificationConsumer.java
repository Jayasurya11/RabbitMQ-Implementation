package com.jayasurya.order_service.consumer.topic;

import com.jayasurya.order_service.dto.OrderEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class TopicNotificationConsumer {

    @RabbitListener(queues = "topic.notification.queue")
    public void consume(OrderEvent event) {
        System.out.println("Topic Notification: " + event);
    }
}