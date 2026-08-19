package com.volkankisa.controller;

import com.volkankisa.dto.DtoAddress;
import com.volkankisa.dto.DtoAddressIU;
import com.volkankisa.model.Address;

public interface IRestAddressController {

	public RootEntity<DtoAddress> saveAddress(DtoAddressIU dtoAddressIU);
}
