package com.jayasurya.order_service.config.rabbitmq;

import com.jayasurya.order_service.config.MessageConstants;
import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TopicExchangeConfigs {

    @Bean
    public TopicExchange orderTopicExchange() {
        return new TopicExchange(MessageConstants.ORDER_TOPIC_EXCHANGE);
    }

    @Bean
    public Queue topicInventoryQueue() {
        return QueueBuilder.durable(MessageConstants.TOPIC_INVENTORY_QUEUE).build();
    }

    @Bean
    public Queue topicPaymentQueue() {
        return QueueBuilder.durable(MessageConstants.TOPIC_PAYMENT_QUEUE).build();
    }

    @Bean
    public Queue topicNotificationQueue() {
        return QueueBuilder.durable(MessageConstants.TOPIC_NOTIFICATION_QUEUE).build();
    }

    @Bean
    public Queue topicAnalyticsQueue() {
        return QueueBuilder.durable(MessageConstants.TOPIC_ANALYTICS_QUEUE).build();
    }

    @Bean
    public Binding topicInventoryBinding(
            @Qualifier("topicInventoryQueue") Queue queue,
            TopicExchange orderTopicExchange) {

        return BindingBuilder
                .bind(queue)
                .to(orderTopicExchange)
                .with(MessageConstants.ORDER_CREATED);
    }
    @Bean
    public Binding topicNotificationBinding(
            @Qualifier("topicNotificationQueue") Queue queue,
            TopicExchange orderTopicExchange) {

        return BindingBuilder
                .bind(queue)
                .to(orderTopicExchange)
                .with("order.*");
    }

    @Bean
    public Binding topicAnalyticsBinding(
            @Qualifier("topicAnalyticsQueue") Queue queue,
            TopicExchange orderTopicExchange) {

        return BindingBuilder
                .bind(queue)
                .to(orderTopicExchange)
                .with("#");
    }
    @Bean
    public Binding topicPaymentBinding(
            @Qualifier("topicPaymentQueue") Queue queue,
            TopicExchange orderTopicExchange) {

        return BindingBuilder
                .bind(queue)
                .to(orderTopicExchange)
                .with("payment.*");
    }


}
