
package com.jayasurya.order_service.config;

import org.springframework.amqp.core.AmqpAdmin;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQDiagnostic {

//    @Bean
//    public ApplicationRunner testRabbitMQ(AmqpAdmin admin) {
//
//        return args -> {
//
//            System.out.println("Starting RabbitMQ diagnostic...");
//
//            var exchange =
//                    new DirectExchange("order.exchange");
//
//            var queue =
//                    QueueBuilder.durable("order.queue").build();
//
//            admin.declareExchange(exchange);
//            admin.declareQueue(queue);
//
//            admin.declareBinding(
//                    BindingBuilder.bind(queue)
//                            .to(exchange)
//                            .with("order.created")
//            );
//
//            System.out.println(
//                    "RabbitMQ topology declared successfully!"
//            );
//        };
//    }
}
