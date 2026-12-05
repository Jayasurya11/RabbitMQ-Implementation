package com.jayasurya.order_service.consumer.fanout;


import com.jayasurya.order_service.config.MessageConstants;
import com.jayasurya.order_service.dto.OrderEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
@Component
public class FanoutAnalyticsConsumer {

    @RabbitListener(queues = MessageConstants.FANOUT_ANALYTICS_QUEUE)
    public void consume(OrderEvent event) {
        System.out.println("[Fanout Analytics Consumer]: " + event);
    }
}
