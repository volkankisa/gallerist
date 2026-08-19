package com.volkankisa.service.impl;

import java.util.Date;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.volkankisa.dto.DtoAddress;
import com.volkankisa.dto.DtoAddressIU;
import com.volkankisa.exception.BaseException;
import com.volkankisa.exception.ErrorMessage;
import com.volkankisa.exception.MessageType;
import com.volkankisa.model.Address;
import com.volkankisa.repository.AddressRepository;
import com.volkankisa.service.IAddressService;

@Service
public class AddressServiceImpl implements IAddressService{
	
	@Autowired
	private AddressRepository addressRepository;

	
	private Address createAddress(DtoAddressIU dtoAddressIU) {
		Address address = new Address();
		address.setCreateTime(new Date());
		
		BeanUtils.copyProperties(dtoAddressIU, address);
		
		return address;
	}
	
	
	@Override
	public DtoAddress saveAddress(DtoAddressIU dtoAddressIU) {
		DtoAddress dtoAddress = new DtoAddress();
		
		Address savedAddress = addressRepository.save(createAddress(dtoAddressIU));
		
		BeanUtils.copyProperties(savedAddress, dtoAddress);
		
		return dtoAddress;
	}

	
}
