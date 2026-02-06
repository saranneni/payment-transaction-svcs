package com.payment.transaction.svcs.dto.request;
import lombok.Data;
@Data
public class PaymentEventRequest {
 private String eventType;
 private String payload;
 private  String sourceSystem;
}
