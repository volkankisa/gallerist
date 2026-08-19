package com.volkankisa.service;

import com.volkankisa.dto.DtoCustomer;
import com.volkankisa.dto.DtoCustomerIU;

public interface ICustomerService {

	public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU);
}
