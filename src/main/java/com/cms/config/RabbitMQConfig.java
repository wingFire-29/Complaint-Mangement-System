package com.cms.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    
    public static final String COMPLAINT_QUEUE = "complaint-notification-queue";
    
    @Bean
    public Queue complaintQueue() {
        return new Queue(COMPLAINT_QUEUE, false); // non-durable for simpler testing in local
    }
}
