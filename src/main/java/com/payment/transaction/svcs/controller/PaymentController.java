package com.payment.transaction.svcs.controller;

import com.payment.transaction.svcs.dto.request.PaymentEventRequest;
import com.payment.transaction.svcs.dto.request.PaymentRequest;
import com.payment.transaction.svcs.dto.request.UpdateStatusRequest;
import com.payment.transaction.svcs.dto.response.PaymentResponse;
import com.payment.transaction.svcs.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.UUID;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PaymentController {

    @Autowired
    private  PaymentService paymentService;

    // ✅ API 1 - Create Payment
    @PostMapping(value = "/payments", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public PaymentResponse createPayment(@RequestBody @Valid  PaymentRequest request) throws IOException {
        return paymentService.createPayment(request);
    }

    // ✅ API 2 - Update Payment Status
    @PutMapping(value = "/payments/{id}/status", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
    public PaymentResponse updatePaymentStatus(@PathVariable UUID id,
                                               @RequestBody UpdateStatusRequest request) {
        return paymentService.updatePaymentStatus(id, request);
    }

    // ✅ API 3 - Add Payment Event
    @PostMapping(value = "/payments/{id}/events", consumes = APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public void addPaymentEvent(@PathVariable UUID id,
                                @RequestBody PaymentEventRequest request) {
        paymentService.addPaymentEvent(id, request);
    }
}


