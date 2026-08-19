package com.volkankisa.service.impl;

import java.awt.TrayIcon.MessageType;
import java.util.Date;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.volkankisa.dto.DtoAccount;
import com.volkankisa.dto.DtoAddress;
import com.volkankisa.dto.DtoCustomer;
import com.volkankisa.dto.DtoCustomerIU;
import com.volkankisa.exception.BaseException;
import com.volkankisa.exception.ErrorMessage;
import com.volkankisa.model.Account;
import com.volkankisa.model.Address;
import com.volkankisa.model.Customer;
import com.volkankisa.repository.AccountRepository;
import com.volkankisa.repository.AddressRepository;
import com.volkankisa.repository.CustomerRepository;
import com.volkankisa.service.ICustomerService;

@Service
public class CustomerServiceImpl implements ICustomerService{

	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private AddressRepository addressRepository;
	
	@Autowired
	private AccountRepository accountRepository;
	
	private Customer createCustomer(DtoCustomerIU dtoCustomerIU) {
		Optional<Address> optAddress = addressRepository.findById(dtoCustomerIU.getAddressId());
		if (optAddress.isEmpty()) {
			throw new BaseException(
			 new ErrorMessage(com.volkankisa.exception.MessageType.NO_RECORD_EXIST, dtoCustomerIU.getAddressId().toString())
					);
		}
		
		Optional<Account> optAccount = accountRepository.findById(dtoCustomerIU.getAccountId());
		if (optAccount.isEmpty()) {
			throw new BaseException(
			new ErrorMessage(com.volkankisa.exception.MessageType.NO_RECORD_EXIST, dtoCustomerIU.getAccountId().toString())
					);
		}
		
		
		
		Customer customer = new Customer();
		customer.setCreateTime(new Date());
		BeanUtils.copyProperties(dtoCustomerIU, customer);
		
		customer.setAddress(optAddress.get());
		customer.setAccount(optAccount.get());
		
		
		
		return customer;
	}
	
	
	@Override
	public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU) {
		DtoCustomer dtoCustomer = new DtoCustomer();
		DtoAddress dtoAddress = new DtoAddress();
		DtoAccount dtoAccount = new DtoAccount();
		
		Customer savedCustomer = customerRepository.save(createCustomer(dtoCustomerIU));
		
		BeanUtils.copyProperties(savedCustomer, dtoCustomer);
		BeanUtils.copyProperties(savedCustomer.getAddress(), dtoAddress);
		BeanUtils.copyProperties(savedCustomer.getAccount(), dtoAccount);
		
		dtoCustomer.setAddress(dtoAddress);
		dtoCustomer.setAccount(dtoAccount);
		
		return dtoCustomer;
	}

}
