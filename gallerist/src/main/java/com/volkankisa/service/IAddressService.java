package com.volkankisa.service;

import com.volkankisa.dto.DtoAddress;
import com.volkankisa.dto.DtoAddressIU;

public interface IAddressService {

	public DtoAddress saveAddress(DtoAddressIU dtoAddressIU);
}
