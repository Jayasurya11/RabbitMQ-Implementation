package com.jayasurya.order_service.consumer.direct;



import com.jayasurya.order_service.config.MessageConstants;
import com.jayasurya.order_service.dto.OrderEvent;

import com.rabbitmq.client.Channel;
import org.springframework.amqp.core.Message;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class OrderConsumer {

//    @RabbitListener(queues = MessageConstants.DIRECT_ORDER_QUEUE)
//    public void consumeOrder(OrderEvent event) {
//        if(event.totalAmount().intValue()<0){
//                // permanent error: bad payload
//                throw new AmqpRejectAndDontRequeueException("Invalid order " + event.orderId());
//
//        }
//        System.out.println("[Direct Order Consumer] "+event);
//    }

    @RabbitListener(
            queues = MessageConstants.DIRECT_ORDER_QUEUE,
            ackMode = "MANUAL"
    )
    public void consumeOrder(
            OrderEvent event,
            Channel channel,
            Message message) throws IOException {

        long deliveryTag = message.getMessageProperties()
                .getDeliveryTag();

        if (event.totalAmount().intValue() < 0) {

            channel.basicNack(deliveryTag, false, false);
            return;
        }

        System.out.println("[Direct Order Consumer] " + event);

        channel.basicAck(deliveryTag, false);
    }
}