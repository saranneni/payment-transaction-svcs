package com.payment.transaction.svcs.persistence.repo;

import com.payment.transaction.svcs.persistence.entity.VlsCustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VlsCustomerRepository extends JpaRepository<VlsCustomer, String> {

    Optional<VlsCustomer> findByCustomerId(String customerId);

}
