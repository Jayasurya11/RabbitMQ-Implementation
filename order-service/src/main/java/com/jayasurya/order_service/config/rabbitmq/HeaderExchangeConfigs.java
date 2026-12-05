package com.jayasurya.order_service.config.rabbitmq;

import com.jayasurya.order_service.config.MessageConstants;
import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class HeaderExchangeConfigs {

    @Bean
    public HeadersExchange orderHeadersExchange() {
        return new HeadersExchange(MessageConstants.ORDER_HEADERS_EXCHANGE);
    }

    @Bean
    public Queue indiaQueue() {
        return QueueBuilder.durable(MessageConstants.HEADER_INDIA_QUEUE).build();
    }

    @Bean
    public Queue highPriorityQueue() {
        return QueueBuilder.durable(MessageConstants.HEADER_HIGH_QUEUE).build();
    }
    @Bean
    public Queue indiaAndHighPriorityQueue(){
        return QueueBuilder.durable(MessageConstants.HEADER_INDIA_AND_HIGH_QUEUE).build();
    }
    @Bean
    public Queue indiaOrHighPriorityQueue(){
        return QueueBuilder.durable(MessageConstants.HEADER_INDIA_OR_HIGH_QUEUE).build();
    }


    @Bean
    public Binding indiaBinding(
            Queue indiaQueue,
            HeadersExchange orderHeadersExchange) {

        return BindingBuilder
                .bind(indiaQueue)
                .to(orderHeadersExchange)
                .where("region")
                .matches("INDIA");
    }
    @Bean
    public Binding priorityBinding(
            Queue highPriorityQueue,
            HeadersExchange orderHeadersExchange) {

        return BindingBuilder
                .bind(highPriorityQueue)
                .to(orderHeadersExchange)
                .where("priority")
                .matches("HIGH");
    }


    @Bean
    public Binding bindAll(Queue indiaAndHighPriorityQueue, HeadersExchange headersExchange) {
        return BindingBuilder.bind(indiaAndHighPriorityQueue)
                .to(headersExchange)
                .whereAll(Map.of("region", "INDIA", "priority", "India"))
                .match();
    }


    @Bean
    public Binding bindAny(Queue indiaOrHighPriorityQueue, HeadersExchange headersExchange) {
        return BindingBuilder.bind(indiaOrHighPriorityQueue)
                .to(headersExchange)
                .whereAny(Map.of("region", "INDIA", "priority", "India"))
                .match();
    }
}
