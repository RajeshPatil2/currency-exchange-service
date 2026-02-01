package com.example.currencyexchange.repository;

import com.example.currencyexchange.entity.ExchangeValue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExchangeValueRepository extends JpaRepository<ExchangeValue, Long> {

	ExchangeValue findByFromCurrencyAndToCurrency(String fromCurrency, String toCurrency);
}
