package com.jayasurya.order_service.config.rabbitmq;

import com.jayasurya.order_service.config.MessageConstants;
import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FanoutExchangeConfigs {

    @Bean
    public FanoutExchange orderFanoutExchange() {
        return new FanoutExchange(MessageConstants.ORDER_FANOUT_EXCHANGE);
    }

    @Bean
    public Queue inventoryQueue() {
        return QueueBuilder.durable(MessageConstants.FANOUT_INVENTORY_QUEUE).build();
    }

    @Bean
    public Queue notificationQueue() {
        return QueueBuilder.durable(MessageConstants.FANOUT_NOTIFICATION_QUEUE).build();
    }

    @Bean
    public Queue analyticsQueue() {
        return QueueBuilder.durable(MessageConstants.FANOUT_ANALYTICS_QUEUE).build();
    }
    @Bean
    public Binding inventoryBinding(
            Queue inventoryQueue,
            FanoutExchange orderFanoutExchange) {

        return BindingBuilder
                .bind(inventoryQueue)
                .to(orderFanoutExchange);
    }

    @Bean
    public Binding notificationBinding(
            Queue notificationQueue,
            FanoutExchange orderFanoutExchange) {

        return BindingBuilder
                .bind(notificationQueue)
                .to(orderFanoutExchange);
    }

    @Bean
    public Binding analyticsBinding(
            Queue analyticsQueue,
            FanoutExchange orderFanoutExchange) {

        return BindingBuilder
                .bind(analyticsQueue)
                .to(orderFanoutExchange);
    }
}
