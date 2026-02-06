package com.payment.transaction.svcs.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "payment_events")
public class PaymentEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "payment_id", nullable = false)
    private Payment payment;

    @Column(name = "event_type", length = 50)
    private String eventType;

    @Column(columnDefinition = "jsonb")
    private String payload;

    @Column(name = "source_system", length = 50)   // ✅ ADD THIS
    private String sourceSystem;

    @Column(name = "received_at", nullable = false)
    private LocalDateTime receivedAt;
}

