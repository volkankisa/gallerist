package com.volkankisa.service;

import com.volkankisa.dto.DtoGalleristIU;
import com.volkankisa.model.DtoGallerist;

public interface IGalleristService {

	public DtoGallerist saveGallerist(DtoGalleristIU dtoGalleristIU);
}
