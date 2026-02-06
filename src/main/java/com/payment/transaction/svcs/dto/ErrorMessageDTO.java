package com.payment.transaction.svcs.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ErrorMessageDTO {

    private String messageCode;
    private String messageText;
}
