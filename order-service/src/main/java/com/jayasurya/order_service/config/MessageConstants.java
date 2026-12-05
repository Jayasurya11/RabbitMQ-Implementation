package com.jayasurya.order_service.config;

public final class MessageConstants {



    public static final String ORDER_DIRECT_EXCHANGE = "order.exchange";
    public static final String ORDER_FANOUT_EXCHANGE = "order.fanout.exchange";
    public static final String ORDER_TOPIC_EXCHANGE = "order.topic.exchange";
    public static  final String ORDER_HEADERS_EXCHANGE = "order.headers.exchange";

    public static final String ORDER_CREATED= "order.created";
    public static final String DIRECT_ORDER_QUEUE = "order.queue";


    public static final String FANOUT_INVENTORY_QUEUE = "fanout.inventory.queue";
    public static final String FANOUT_NOTIFICATION_QUEUE = "fanout.notification.queue";
    public static final String FANOUT_ANALYTICS_QUEUE = "fanout.analytics.queue";

    public static final String TOPIC_NOTIFICATION_QUEUE = "topic.notification.queue";
    public static final String TOPIC_INVENTORY_QUEUE = "topic.inventory.queue";
    public static final String TOPIC_ANALYTICS_QUEUE = "topic.analytics.queue";
    public static final String TOPIC_PAYMENT_QUEUE = "topic.payment.queue";

    public static final String HEADER_INDIA_QUEUE = "header.india.queue";
    public static final String HEADER_HIGH_QUEUE = "header.high.queue";
    public static final String HEADER_INDIA_AND_HIGH_QUEUE = "header.india-and-high.queue";
    public static final String HEADER_INDIA_OR_HIGH_QUEUE = "header.india-or-high.queue";


    // Dead Letter Queue and Exchange
    public static final String DLX = "order.dlx";
    public static final String DLQ = "order.dlq";
    public static final String DLQ_ROUTING_KEY = "order.failed";

}
