package com.lsg.payment.ingestor.service;

import com.lsg.payment.ingestor.PaymentProducer;
import com.lsg.payment.ingestor.dto.PaymentRequest;
import com.lsg.payment.ingestor.entity.Account;
import com.lsg.payment.ingestor.event.PaymentEvent;
import com.lsg.payment.ingestor.exception.DuplicatePaymentException;
import com.lsg.payment.ingestor.exception.ResourceNotFoundException;
import com.lsg.payment.ingestor.exception.UnprocessableException;
import com.lsg.payment.ingestor.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PaymentService {

    private final AccountRepository accountRepository;
    private final PaymentProducer producer;

    // ✅ Idempotency store (thread-safe)
    private final Set<UUID> processedPayments = ConcurrentHashMap.newKeySet();

    public PaymentService(AccountRepository accountRepository, PaymentProducer producer) {
        this.accountRepository = accountRepository;
        this.producer = producer;
    }

    public UUID processPayment(PaymentRequest request) {

        // 🔵 409 - Duplicate payment check
        if (!processedPayments.add(request.getPaymentId())) {
            throw new DuplicatePaymentException(
                    "Duplicate paymentId: " + request.getPaymentId()
            );
        }

        // 🔴 404 - Debit account not found
        Account debit = accountRepository.findById(request.getDebitAccountId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Debit account not found: " + request.getDebitAccountId()
                ));

        // 🔴 404 - Credit account not found
        Account credit = accountRepository.findById(request.getCreditAccountId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Credit account not found: " + request.getCreditAccountId()
                ));

        // 🟠 422 - Account suspended
        if (!"ACTIVE".equalsIgnoreCase(debit.getStatus())) {
            throw new UnprocessableException(
                    "Account is suspended: " + debit.getAccountId()
            );
        }

        if (!"ACTIVE".equalsIgnoreCase(credit.getStatus())) {
            throw new UnprocessableException(
                    "Account is suspended: " + credit.getAccountId()
            );
        }

        // ✅ Build Kafka event
        PaymentEvent event = new PaymentEvent(
                request.getPaymentId(),
                request.getDebitAccountId(),
                request.getCreditAccountId(),
                request.getAmount(),
                request.getCurrency(),
                request.getReference(),
                request.getTimestamp()
        );

        // 🚀 Publish to Kafka
        producer.send(event);

        return request.getPaymentId();
    }
}