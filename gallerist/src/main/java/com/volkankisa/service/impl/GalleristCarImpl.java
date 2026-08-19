package com.volkankisa.service.impl;

import java.util.Date;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.volkankisa.model.DtoGallerist;
import com.volkankisa.dto.DtoAddress;
import com.volkankisa.dto.DtoCar;
import com.volkankisa.dto.DtoGalleristCar;
import com.volkankisa.dto.DtoGalleristCarIU;
import com.volkankisa.exception.BaseException;
import com.volkankisa.exception.ErrorMessage;
import com.volkankisa.exception.MessageType;
import com.volkankisa.model.Car;
import com.volkankisa.model.Gallerist;
import com.volkankisa.model.GalleristCar;
import com.volkankisa.repository.CarRepository;
import com.volkankisa.repository.GalleristCarRepository;
import com.volkankisa.repository.GalleristRepository;
import com.volkankisa.service.IGalleristCarService;

@Service
public class GalleristCarImpl implements IGalleristCarService{
	
	@Autowired
	private GalleristCarRepository galleristCarRepository;
	
	@Autowired
	private GalleristRepository galleristRepository;
	
	@Autowired
	private CarRepository carRepository;

	private GalleristCar createGalleristCar(DtoGalleristCarIU dtoGalleristCarIU) {
		GalleristCar galleristCar = new GalleristCar();
		
		galleristCar.setCreateTime(new Date());
		
		Optional<Gallerist> optGallerist = galleristRepository.findById(dtoGalleristCarIU.getGalleristId());
		if (optGallerist.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoGalleristCarIU.getGalleristId().toString()));
		}
		
		galleristCar.setGallerist(optGallerist.get());
		
		Optional<Car> optCar = carRepository.findById(dtoGalleristCarIU.getCarId());
		if (optCar.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoGalleristCarIU.getCarId().toString()));
		}
		galleristCar.setCar(optCar.get());
			
		
		return galleristCar;
	}

	@Override
	public DtoGalleristCar saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU) {
		DtoGalleristCar dtoGalleristCar = new DtoGalleristCar();
		DtoGallerist dtoGallerist = new DtoGallerist();
		DtoCar dtoCar = new DtoCar();
		
		DtoAddress dtoAddress = new DtoAddress();
		
		GalleristCar savedGalleristCar = galleristCarRepository.save(createGalleristCar(dtoGalleristCarIU));
		
		BeanUtils.copyProperties(savedGalleristCar, dtoGalleristCar);
		BeanUtils.copyProperties(savedGalleristCar.getCar(),dtoCar);
		BeanUtils.copyProperties(savedGalleristCar.getGallerist().getAddress(), dtoAddress);
		
		BeanUtils.copyProperties(savedGalleristCar.getGallerist(), dtoGallerist);
		
		dtoGallerist.setAddress(dtoAddress);
		dtoGalleristCar.setGalleristCar(dtoGallerist);
		dtoGalleristCar.setCar(dtoCar);
		
		
		return dtoGalleristCar;
	}

	
	
	

}
