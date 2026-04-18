package com.lsg.payment.ingestor.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
public class PaymentRequest {

    @NotNull
    private UUID paymentId;

    @NotBlank
    private String debitAccountId;

    @NotBlank
    private String creditAccountId;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal amount;

    @NotBlank
    @Size(min = 3, max = 3)
    private String currency;

    @Size(max = 35)
    private String reference;

    @NotNull
    @PastOrPresent
    private Instant timestamp;
}
