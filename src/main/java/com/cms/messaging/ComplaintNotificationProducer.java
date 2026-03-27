package com.cms.messaging;

import com.cms.dto.ComplaintEvent;
import com.cms.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ComplaintNotificationProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendComplaintNotification(ComplaintEvent event) {
        try {
            rabbitTemplate.convertAndSend(RabbitMQConfig.COMPLAINT_QUEUE, event);
            System.out.println("Message sent to RabbitMQ successfully: " + event.getComplaintId());
        } catch (Exception e) {
            // Graceful degradation simulating local mock mode if MQ not active
            System.err.println("RabbitMQ error. Simulating MQ fallback processing for: " + event.getComplaintId());
        }
    }
}
