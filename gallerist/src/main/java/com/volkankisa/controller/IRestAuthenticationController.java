package com.volkankisa.controller;

import com.volkankisa.dto.AuthRequest;
import com.volkankisa.dto.AuthResponse;
import com.volkankisa.dto.DtoUser;
import com.volkankisa.dto.RefreshTokenRequest;

public interface IRestAuthenticationController {

	public RootEntity<DtoUser> register(AuthRequest input);
	
	public RootEntity<AuthResponse> authenticate(AuthRequest input);
	
	public RootEntity<AuthResponse> refreshToken(RefreshTokenRequest input);
}
