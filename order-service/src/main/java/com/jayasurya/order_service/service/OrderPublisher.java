package com.jayasurya.order_service.service;


import com.jayasurya.order_service.config.MessageConstants;
import com.jayasurya.order_service.dto.OrderEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderPublisher {

    private final RabbitTemplate rabbitTemplate;

    public void publishOrderDirect(OrderEvent event) {
        rabbitTemplate.convertAndSend(
                MessageConstants.ORDER_DIRECT_EXCHANGE,
                MessageConstants.ORDER_CREATED,
                event
        );

    }

    public void publishOrderToAllServicesFanout(OrderEvent event) {

        rabbitTemplate.convertAndSend(
                MessageConstants.ORDER_FANOUT_EXCHANGE,
                "",
                event
        );


    }
    public void publishOrderToTopic(
            String routingKey,
            OrderEvent event) {

        rabbitTemplate.convertAndSend(
                MessageConstants.ORDER_TOPIC_EXCHANGE,
                routingKey,
                event
        );
    }
    public void publishWithBothHeaders(OrderEvent event) {

        rabbitTemplate.convertAndSend(
                MessageConstants.ORDER_HEADERS_EXCHANGE,
                "",
                event,
                message -> {

                    message.getMessageProperties()
                            .setHeader("region", "INDIA");

                    message.getMessageProperties()
                            .setHeader("priority", "HIGH");

                    return message;
                }
        );
    }
    public void publishWithHighPriorityHeaders(OrderEvent event) {

        rabbitTemplate.convertAndSend(
                MessageConstants.ORDER_HEADERS_EXCHANGE,
                "",
                event,
                message -> {

                    message.getMessageProperties()
                            .setHeader("priority", "HIGH");

                    return message;
                }
        );
    }
    public void publishWithIndiaHeaders(OrderEvent event) {

        rabbitTemplate.convertAndSend(
                MessageConstants.ORDER_HEADERS_EXCHANGE,
                "",
                event,
                message -> {

                    message.getMessageProperties()
                            .setHeader("region", "INDIA");

                    return message;
                }
        );
    }
}
