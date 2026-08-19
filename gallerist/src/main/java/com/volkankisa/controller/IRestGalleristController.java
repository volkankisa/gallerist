package com.volkankisa.controller;

import com.volkankisa.dto.DtoGalleristIU;
import com.volkankisa.model.DtoGallerist;

public interface IRestGalleristController {
	
	public RootEntity<DtoGallerist> saveGallerist(DtoGalleristIU dtoGalleristIU);

}
