package com.payment.transaction.svcs.persistence.repo;

import com.payment.transaction.svcs.persistence.entity.PaymentStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentStatusHistoryRepository extends JpaRepository<PaymentStatusHistory, Long> {
}

