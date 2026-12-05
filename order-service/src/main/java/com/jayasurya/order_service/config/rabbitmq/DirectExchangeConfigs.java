package com.jayasurya.order_service.config.rabbitmq;

import com.jayasurya.order_service.config.MessageConstants;
import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DirectExchangeConfigs {


    @Bean
    public DirectExchange orderExchange() {
        return new DirectExchange(MessageConstants.ORDER_DIRECT_EXCHANGE);
    }

    @Bean
    public Queue orderQueue() {
        return QueueBuilder.durable(MessageConstants.DIRECT_ORDER_QUEUE).deadLetterExchange(MessageConstants.DLX)
                .deadLetterRoutingKey(MessageConstants.DLQ_ROUTING_KEY).build();
    }

    @Bean
    public Binding orderBinding() {
        return BindingBuilder
                .bind(orderQueue())
                .to(orderExchange())
                .with(MessageConstants.ORDER_CREATED);
    }



    @Bean
    public DirectExchange deadLetterExchange() {
        return new DirectExchange(MessageConstants.DLX);
    }
    @Bean
    public Queue deadLetterQueue() {
        return QueueBuilder.durable(MessageConstants.DLQ).build();
    }
    @Bean
    public Binding deadLetterBinding(
            Queue deadLetterQueue,
            DirectExchange deadLetterExchange) {

        return BindingBuilder.bind(deadLetterQueue)
                .to(deadLetterExchange)
                .with(MessageConstants.DLQ_ROUTING_KEY);
    }


    @Bean
    public JacksonJsonMessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
