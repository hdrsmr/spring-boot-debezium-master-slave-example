package com.youtube.javapuzzle.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "customer-topic", groupId = "master-service-group")
    public void listen(String message) {
        
        log.info("========================================");
        log.info("Received message from Kafka topic [customer-topic]:");
        log.info("Message: {}", message);
        log.info("========================================");
    }
}
