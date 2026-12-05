package com.jayasurya.order_service.consumer.topic;

import com.jayasurya.order_service.config.MessageConstants;
import com.jayasurya.order_service.dto.OrderEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class TopicPaymentConsumer {
    @RabbitListener(queues = MessageConstants.TOPIC_PAYMENT_QUEUE)
    public void consume(OrderEvent event) {
        System.out.println("Topic Payment: " + event);
    }
}
