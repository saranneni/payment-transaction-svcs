package com.payment.transaction.svcs.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Data
@NoArgsConstructor(force = true)

public class PaymentRequest {
    @NotBlank(message = "Payment reference cannot be null or empty")
    private String paymentReference;
    @NotBlank (message = "Customer id cannot be null or empty")
    private String customerId;
    @NotNull (message = "amount Cannot be null or empty")
    private BigDecimal amount;
    @NotNull (message = "currency Cannot be null or empty")
    private String currency;
    @NotNull (message = "payment method Cannot be null or empty")
    private String paymentMethod;
    @NotNull(message = "payment rail Cannot be null or empty")
    private String paymentRail;
    private String description;
}
