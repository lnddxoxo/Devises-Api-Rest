package com.banque.essaiRest_api.controller;

import com.banque.essaiRest_api.ExchangeRate;
import com.banque.essaiRest_api.service.ExchangeRateService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/api/v1/rates")

public class ExchangeRateController {
    private final ExchangeRateService exchangeRateService;

    public ExchangeRateController(ExchangeRateService exchangeRateService) {
        this.exchangeRateService = exchangeRateService;
    }


    @GetMapping
    public List<ExchangeRate> getAllRates(){
        return exchangeRateService.getAllRates();

    }

    @PostMapping("/rates")
    public ExchangeRate createRate(@RequestBody ExchangeRate newRate) {
        return exchangeRateService.saveRate(newRate);
    }
}
