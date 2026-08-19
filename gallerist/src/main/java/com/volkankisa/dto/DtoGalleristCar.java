package com.volkankisa.dto;

import com.volkankisa.model.Car;
import com.volkankisa.model.DtoGallerist;
import com.volkankisa.model.Gallerist;
import com.volkankisa.model.GalleristCar;

import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoGalleristCar extends DtoBase{

	private DtoGallerist galleristCar;
	
	private DtoCar car;
}
