package com.volkankisa.controller;

import com.volkankisa.dto.CurrencyRatesResponse;

public interface IRestCurrencyRatesController {

	public RootEntity<CurrencyRatesResponse> getCurrencyRates(String startDate,String endDate);
}
