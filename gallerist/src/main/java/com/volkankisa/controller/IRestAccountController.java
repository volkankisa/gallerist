package com.volkankisa.controller;

import com.volkankisa.dto.DtoAccount;
import com.volkankisa.dto.DtoAccountIU;

public interface IRestAccountController {

	public RootEntity<DtoAccount> saveAccount(DtoAccountIU dtoAccountIU);

}
