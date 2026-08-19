package com.volkankisa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.volkankisa.model.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long>{

}
