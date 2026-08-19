package com.volkankisa.service;

import com.volkankisa.controller.RootEntity;
import com.volkankisa.dto.CurrencyRatesResponse;

public interface ICurrencyRatesService {

	public CurrencyRatesResponse getCurrencyRates(String startDate,String endDate);
}
