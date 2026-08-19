package com.volkankisa.controller;

import com.volkankisa.dto.DtoAccountIU;
import com.volkankisa.dto.DtoCustomer;
import com.volkankisa.dto.DtoCustomerIU;

public interface IRestCustomerController {

	public RootEntity<DtoCustomer> saveCustomer(DtoCustomerIU dtoCustomerIU);
}
