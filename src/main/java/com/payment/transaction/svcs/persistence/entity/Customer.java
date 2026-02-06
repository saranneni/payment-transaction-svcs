package com.payment.transaction.svcs.persistence.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

public class Customer {
    @Id
    @Column(name = "customer_id")
    private Long customerId;

    @ManyToOne
    //@JoinColumn(name = "payment_id", nullable = false)
    //private Payment payment;
    private  String customerType;

    @Column(name = "event_type", length = 50)
    private String eventType;

    @Column(columnDefinition = "jsonb")
    private String payload;

    @Column(name = "source_system", length = 50)   // ✅ ADD THIS
    private String sourceSystem;

    @Column(name = "received_at", nullable = false)
    private LocalDateTime receivedAt;
}



