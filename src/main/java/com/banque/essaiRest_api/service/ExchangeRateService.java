package com.banque.essaiRest_api.service;

import com.banque.essaiRest_api.ExchangeRate;
import com.banque.essaiRest_api.repository.ExchangeRateRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExchangeRateService {
    private final ExchangeRateRepository exchangeRateRepository;

    public ExchangeRateService(ExchangeRateRepository exchangeRateRepository) {
        this.exchangeRateRepository = exchangeRateRepository;
    }

    public  List<ExchangeRate>getAllRates(){
        return this.exchangeRateRepository.findAll();

    }

    public ExchangeRate saveRate(ExchangeRate rate){
        return this.exchangeRateRepository.save(rate);
    }
}
