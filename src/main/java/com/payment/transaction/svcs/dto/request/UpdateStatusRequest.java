package com.payment.transaction.svcs.dto.request;
import lombok.Data;

@Data

public class UpdateStatusRequest {
    private String newStatus;
    private String reasonCode;
}
