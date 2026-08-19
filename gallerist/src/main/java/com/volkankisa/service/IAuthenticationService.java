package com.volkankisa.service;

import com.volkankisa.dto.AuthRequest;
import com.volkankisa.dto.AuthResponse;
import com.volkankisa.dto.DtoUser;
import com.volkankisa.dto.RefreshTokenRequest;
import com.volkankisa.model.RefreshToken;

public interface IAuthenticationService {

	public DtoUser register(AuthRequest input);
	
	public AuthResponse authenticate(AuthRequest input);
	
	public AuthResponse refreshToken(RefreshTokenRequest input);
}
