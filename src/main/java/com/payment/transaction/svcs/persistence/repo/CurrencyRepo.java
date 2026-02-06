package com.payment.transaction.svcs.persistence.repo;

import com.payment.transaction.svcs.persistence.entity.Currency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CurrencyRepo extends JpaRepository<Currency,String> {

    List<Currency> findByCurrencyCode(String currencyCode);

}
