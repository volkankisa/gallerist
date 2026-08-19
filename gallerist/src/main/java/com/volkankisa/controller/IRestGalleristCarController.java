package com.volkankisa.controller;

import com.volkankisa.dto.DtoGalleristCar;
import com.volkankisa.dto.DtoGalleristCarIU;

public interface IRestGalleristCarController {

	public RootEntity<DtoGalleristCar> saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU);
}
