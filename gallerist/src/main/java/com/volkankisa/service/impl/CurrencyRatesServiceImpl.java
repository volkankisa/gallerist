package com.volkankisa.service.impl;



import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.volkankisa.dto.CurrencyRatesResponse;
import com.volkankisa.exception.BaseException;
import com.volkankisa.exception.ErrorMessage;
import com.volkankisa.exception.MessageType;
import com.volkankisa.service.ICurrencyRatesService;

@Service
public class CurrencyRatesServiceImpl implements ICurrencyRatesService{

	@Override
	public CurrencyRatesResponse getCurrencyRates(String startDate, String endDate) {
		//https://evds3.tcmb.gov.tr/igmevdsms-dis/series=TP.DK.USD.A.YTL&startDate=18-08-2026&endDate=18-08-2026&type=json
		
		String rootURL = "https://evds3.tcmb.gov.tr/igmevdsms-dis/";
		String series = "TP.DK.USD.A.YTL";
		String type = "json";
		
		String endpoint = rootURL+"series="+series+"&startDate="+startDate+"&endDate="+endDate+"&type="+type;
		
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.set("key", "pq1Nk6D2nX");
		
		HttpEntity<?> httpEntity = new HttpEntity<>(httpHeaders);
		
		RestTemplate restTemplate = new RestTemplate();
		
		try {
			ResponseEntity<CurrencyRatesResponse> response = restTemplate.exchange(endpoint,HttpMethod.GET,httpEntity,new ParameterizedTypeReference<CurrencyRatesResponse>() {
			});
			if (response.getStatusCode().is2xxSuccessful()) {
				return response.getBody();
			}
			
		} catch (Exception e) {
			throw new BaseException(new ErrorMessage(MessageType.CURRENCY_RATES_IS_OCCURED, e.getMessage()));
		}
		return null;
		
	}

}
