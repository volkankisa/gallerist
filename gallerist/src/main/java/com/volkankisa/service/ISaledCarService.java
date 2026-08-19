package com.volkankisa.service;

import com.volkankisa.dto.DtoSaledCar;
import com.volkankisa.dto.DtoSaledCarIU;

public interface ISaledCarService {
	
	public DtoSaledCar buyCar(DtoSaledCarIU dtoSaledCarIU);

}
