package com.volkankisa.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CurrencyRatesResponse {
	
	private Integer totalCount;
	
	private List<CurrencyRatesItems> items;
	
	
/*
	{
	    "totalCount": 1,
	    "items": [
	        {
	            "Tarih": "18-08-2026",
	            "TP_DK_USD_A_YTL": "47.81090000",
	            "UNIXTIME": {
	                "$numberLong": "1787000400"
	            }
	        }
	    ]
	}
	*/
	
}
