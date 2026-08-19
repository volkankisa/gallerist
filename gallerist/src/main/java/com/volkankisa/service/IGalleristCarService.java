package com.volkankisa.service;

import com.volkankisa.model.DtoGallerist;
import com.volkankisa.dto.DtoGalleristCar;
import com.volkankisa.dto.DtoGalleristCarIU;

public interface IGalleristCarService {

	public DtoGalleristCar saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU);
}
