package com.volkankisa.controller;

import com.volkankisa.dto.DtoSaledCar;
import com.volkankisa.dto.DtoSaledCarIU;

public interface IRestSaledCarController{

	public RootEntity<DtoSaledCar> buyCar(DtoSaledCarIU dtoSaledCarIU);
}
