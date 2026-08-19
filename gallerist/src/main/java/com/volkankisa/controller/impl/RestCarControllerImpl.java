package com.volkankisa.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.volkankisa.controller.IRestCarController;
import com.volkankisa.controller.RestBaseController;
import com.volkankisa.controller.RootEntity;
import com.volkankisa.dto.DtoCar;
import com.volkankisa.dto.DtoCarIU;
import com.volkankisa.service.ICarService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("rest/api/car")
public class RestCarControllerImpl extends RestBaseController implements IRestCarController{

	@Autowired
	private ICarService carService;
	
	@PostMapping("/save")
	@Override
	public RootEntity<DtoCar> saveCar(@Valid @RequestBody DtoCarIU dtoCarIU) {
		return ok(carService.saveCar(dtoCarIU));
	}

}
