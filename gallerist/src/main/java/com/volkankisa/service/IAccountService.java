package com.volkankisa.service;

import com.volkankisa.dto.DtoAccount;
import com.volkankisa.dto.DtoAccountIU;

public interface IAccountService {

	public DtoAccount saveAccount(DtoAccountIU dtoAccountIU);
}
