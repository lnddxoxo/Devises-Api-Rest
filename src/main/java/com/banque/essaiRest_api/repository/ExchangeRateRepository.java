package com.banque.essaiRest_api.repository;

import com.banque.essaiRest_api.ExchangeRate;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExchangeRateRepository extends JpaRepository<ExchangeRate,Long>{

    List<ExchangeRate> findBybaseCurrencyCode(String baseCurrencyCode);

}
