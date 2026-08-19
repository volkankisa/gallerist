package com.volkankisa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.volkankisa.model.Address;

public interface AddressRepository extends JpaRepository<Address, Long>{

	
}
