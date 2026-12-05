package com.jayasurya.order_service.consumer.header;

import com.jayasurya.order_service.config.MessageConstants;
import com.jayasurya.order_service.dto.OrderEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class HeaderIndiaOrHighPriorityConsumer {


    @RabbitListener(queues = MessageConstants.HEADER_INDIA_OR_HIGH_QUEUE)
    public void consume(OrderEvent event) {
        System.out.println("[Header India or High]" + event);
    }
}
