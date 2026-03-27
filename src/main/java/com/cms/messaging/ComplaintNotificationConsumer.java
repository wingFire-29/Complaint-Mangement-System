package com.cms.messaging;

import com.cms.dto.ComplaintEvent;
import com.cms.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ComplaintNotificationConsumer {

    // Disabled auto-startup in properties if rabbit is down but this listener is ready to process
    @RabbitListener(queues = RabbitMQConfig.COMPLAINT_QUEUE)
    public void consumeMessage(ComplaintEvent event) {
        System.out.println("----------------------------------------");
        System.out.println("MQ CONSUMER: Processing async notification");
        System.out.println("Ticket ID: " + event.getComplaintId());
        System.out.println("Notifying Email: " + event.getCustomerEmail());
        System.out.println("Current Status: " + event.getStatus());
        System.out.println("----------------------------------------");
    }
}
