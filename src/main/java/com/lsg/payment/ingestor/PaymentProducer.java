package com.lsg.payment.ingestor;

import com.lsg.payment.ingestor.event.PaymentEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentProducer {

    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    public PaymentProducer(KafkaTemplate<String, PaymentEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(PaymentEvent event) {
        kafkaTemplate.send(
                "payments.submitted",
                event.getDebitAccountId(), // partition key
                event
        );
    }
}