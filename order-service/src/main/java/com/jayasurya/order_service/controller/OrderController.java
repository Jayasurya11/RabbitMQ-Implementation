package com.jayasurya.order_service.controller;

import com.jayasurya.order_service.dto.OrderEvent;
import com.jayasurya.order_service.service.OrderPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderPublisher orderPublisher;

    @PostMapping
    public String createOrder(@RequestBody OrderEvent event) {

        orderPublisher.publishOrderDirect(event);

//        orderPublisher.publishOrderToAllServicesFanout(event);

//        orderPublisher.publishOrderToTopic("order.created",event);
//        orderPublisher.publishOrderToTopic("payment.received",event);

//        orderPublisher.publishWithHighPriorityHeaders(event);
//        orderPublisher.publishWithIndiaHeaders(event);
//        orderPublisher.publishWithBothHeaders(event);



        return "Order created successfully!";
    }


}