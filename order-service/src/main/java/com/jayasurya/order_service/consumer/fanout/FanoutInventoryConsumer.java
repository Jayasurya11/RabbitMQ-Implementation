package com.jayasurya.order_service.consumer.fanout;

import com.jayasurya.order_service.config.MessageConstants;
import com.jayasurya.order_service.dto.OrderEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class FanoutInventoryConsumer {

    @RabbitListener(queues = MessageConstants.FANOUT_INVENTORY_QUEUE)
    public void consume(OrderEvent event) {
        System.out.println("[Fanout Inventory consumer]: " + event);
    }
}
