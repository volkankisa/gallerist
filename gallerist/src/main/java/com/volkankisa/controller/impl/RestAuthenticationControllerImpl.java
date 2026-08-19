package com.volkankisa.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.volkankisa.controller.IRestAuthenticationController;
import com.volkankisa.controller.RestBaseController;
import com.volkankisa.controller.RootEntity;
import com.volkankisa.dto.AuthRequest;
import com.volkankisa.dto.AuthResponse;
import com.volkankisa.dto.DtoUser;
import com.volkankisa.dto.RefreshTokenRequest;
import com.volkankisa.service.IAuthenticationService;

import jakarta.validation.Valid;

@RestController
public class RestAuthenticationControllerImpl extends RestBaseController implements IRestAuthenticationController{

	@Autowired
	private IAuthenticationService authenticationService;
	
	@PostMapping("/register")
	@Override
	public RootEntity<DtoUser> register(@Valid @RequestBody	AuthRequest input) {
		return ok(authenticationService.register(input));
	}

	@PostMapping("/authenticate")
	@Override
	public RootEntity<AuthResponse> authenticate(@Valid @RequestBody AuthRequest input) {
			return ok(authenticationService.authenticate(input));
	}

	@PostMapping("/refreshToken")
	@Override()
	public RootEntity<AuthResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest input) {
		return ok(authenticationService.refreshToken(input));
	}

}
