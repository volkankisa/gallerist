package com.volkankisa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.volkankisa.model.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long>{

}
