package com.lsg.payment.ingestor.controller;

import com.lsg.payment.ingestor.dto.PaymentRequest;
import com.lsg.payment.ingestor.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> createPayment(@Valid @RequestBody PaymentRequest request) {

        UUID paymentId = service.processPayment(request);

        return ResponseEntity.accepted().body(Map.of(
                "paymentId", paymentId,
                "status", "ACCEPTED"
        ));
    }
}