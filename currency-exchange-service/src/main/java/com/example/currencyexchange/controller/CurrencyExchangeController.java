package com.example.currencyexchange.controller;

import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.currencyexchange.entity.ExchangeValue;
import com.example.currencyexchange.repository.ExchangeValueRepository;

@RestController
@RequestMapping("/currency-exchange")
public class CurrencyExchangeController {

	private final ExchangeValueRepository repository;
	private final Environment environment;

	public CurrencyExchangeController(ExchangeValueRepository repository, Environment environment) {
		this.repository = repository;
		this.environment = environment;
	}

	// ✅ POST - Data Save
	@PostMapping("/add")
	public ExchangeValue addExchangeValue(@RequestBody ExchangeValue exchangeValue) {

		ExchangeValue saved = repository.save(exchangeValue);
		saved.setPort(Integer.parseInt(environment.getProperty("local.server.port")));
		return saved;
	}

	// ✅ GET - Fetch Data
	@GetMapping("/from/{from}/to/{to}")
	public ExchangeValue getExchangeValue(@PathVariable String from, @PathVariable String to) {

		ExchangeValue value = repository.findByFromCurrencyAndToCurrency(from, to);

		value.setPort(Integer.parseInt(environment.getProperty("local.server.port")));
		return value;
	}
}
