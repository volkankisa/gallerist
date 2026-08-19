package com.volkankisa.controller;

import com.volkankisa.dto.DtoCar;
import com.volkankisa.dto.DtoCarIU;

public interface IRestCarController {

	public RootEntity<DtoCar> saveCar(DtoCarIU dtoCarIU);
}
