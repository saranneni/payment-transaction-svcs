package com.payment.transaction.svcs.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.payment.transaction.svcs.dto.ErrorMessageDTO;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
public class PaymentResponse {

    @JsonInclude(Include.NON_NULL)
    private UUID id;
    @JsonInclude(Include.NON_NULL)
    private String paymentReference;
    @JsonInclude(Include.NON_NULL)
    private String customerId;
    @JsonInclude(Include.NON_NULL)
    private BigDecimal amount;
    @JsonInclude(Include.NON_NULL)
    private String currency;
    @JsonInclude(Include.NON_NULL)
    private String paymentMethod;
    @JsonInclude(Include.NON_NULL)
    private String paymentRail;
    @JsonInclude(Include.NON_NULL)
    private String description;
    @JsonInclude(Include.NON_NULL)
    private String status;
    @JsonInclude(Include.NON_NULL)
    private LocalDateTime createdAt;
    @JsonInclude(Include.NON_NULL)
    private LocalDateTime updatedAt;
    @JsonInclude(Include.NON_NULL)
    private List<ErrorMessageDTO> errorMessage;
}

