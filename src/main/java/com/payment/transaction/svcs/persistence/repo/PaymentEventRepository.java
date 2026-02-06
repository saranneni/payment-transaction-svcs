package com.payment.transaction.svcs.persistence.repo;

import com.payment.transaction.svcs.persistence.entity.PaymentEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentEventRepository extends JpaRepository<PaymentEvent, Long> {
}

