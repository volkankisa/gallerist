package com.volkankisa.model;

import com.volkankisa.dto.DtoAddress;
import com.volkankisa.dto.DtoBase;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoGallerist extends DtoBase{

	private String firstName;
	
	private String lastName;
	
	private DtoAddress address;
}
