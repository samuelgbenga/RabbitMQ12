package com.example.task_processor_service;


import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class AuditProducer {

    private final RabbitTemplate rabbitTemplate;

    public AuditProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    // can the producer send more than just a message can it sent an object instead
    public void sendAuditMessage(String message) {
        rabbitTemplate.convertAndSend(
                RabbitConfig.TOPIC_EXCHANGE_NAME,
                "foo.bar.baz",    // routing key
                message
        );
    }
}
