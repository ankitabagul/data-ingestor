package com.lsg.payment.ingestor.event;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class PaymentEvent {

    private UUID paymentId;
    private String debitAccountId;
    private String creditAccountId;
    private BigDecimal amount;
    private String currency;
    private String reference;
    private Instant timestamp;

    // ✅ No-args constructor (needed for Kafka serialization)
    public PaymentEvent() {
    }

    // ✅ All-args constructor (fixes your error)
    public PaymentEvent(UUID paymentId,
                        String debitAccountId,
                        String creditAccountId,
                        BigDecimal amount,
                        String currency,
                        String reference,
                        Instant timestamp) {
        this.paymentId = paymentId;
        this.debitAccountId = debitAccountId;
        this.creditAccountId = creditAccountId;
        this.amount = amount;
        this.currency = currency;
        this.reference = reference;
        this.timestamp = timestamp;
    }

    // ✅ Getters & Setters

    public UUID getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(UUID paymentId) {
        this.paymentId = paymentId;
    }

    public String getDebitAccountId() {
        return debitAccountId;
    }

    public void setDebitAccountId(String debitAccountId) {
        this.debitAccountId = debitAccountId;
    }

    public String getCreditAccountId() {
        return creditAccountId;
    }

    public void setCreditAccountId(String creditAccountId) {
        this.creditAccountId = creditAccountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }
}