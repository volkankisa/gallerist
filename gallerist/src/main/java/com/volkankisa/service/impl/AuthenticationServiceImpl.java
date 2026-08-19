package com.volkankisa.service.impl;

import java.awt.TrayIcon.MessageType;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.volkankisa.dto.AuthRequest;
import com.volkankisa.dto.AuthResponse;
import com.volkankisa.dto.DtoUser;
import com.volkankisa.dto.RefreshTokenRequest;
import com.volkankisa.exception.BaseException;
import com.volkankisa.exception.ErrorMessage;
import com.volkankisa.jwt.JWTService;
import com.volkankisa.model.RefreshToken;
import com.volkankisa.model.User;
import com.volkankisa.repository.RefreshTokenRepository;
import com.volkankisa.repository.UserRepository;
import com.volkankisa.service.IAuthenticationService;

@Service
public class AuthenticationServiceImpl implements IAuthenticationService{

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	@Autowired
	private AuthenticationProvider authenticationProvider;
	
	@Autowired
	private JWTService jwtService;
	
	@Autowired
	private RefreshTokenRepository refreshTokenRepository;
	
	private User createUser(AuthRequest input) {
		User user = new User();
		user.setCreateTime(new Date());
		user.setUsername(input.getUsername());
		user.setPassword(passwordEncoder.encode(input.getPassword()));
		
		return user;
	}
	
	private RefreshToken createRefreshToken(User user) {
		RefreshToken refreshToken = new RefreshToken();
		
		refreshToken.setCreateTime(new Date());
		refreshToken.setExpiredDate(new Date(System.currentTimeMillis() + 1000*60*60*4));
		refreshToken.setRefreshToken(UUID.randomUUID().toString());
		refreshToken.setUser(user);
		
		return refreshToken;
	}
	
	
	@Override
	public DtoUser register(AuthRequest input) {
		DtoUser dtoUser = new DtoUser();
		
		User savedUser = userRepository.save(createUser(input));
		
		BeanUtils.copyProperties(savedUser, dtoUser);
		
		return dtoUser;
	}


	@Override
	public AuthResponse authenticate(AuthRequest input) { 
		
		try {
			UsernamePasswordAuthenticationToken authenticate =
			new UsernamePasswordAuthenticationToken(input.getUsername(), input.getPassword());
			authenticationProvider.authenticate(authenticate);
			
			Optional<User> optionalUserName = userRepository.findByUsername(input.getUsername());
			String accessToken = jwtService.generateToken(optionalUserName.get());
			
			RefreshToken refreshToken = createRefreshToken(optionalUserName.get());
			RefreshToken savedRefreshToken = refreshTokenRepository.save(refreshToken);
			
			return new AuthResponse(accessToken, refreshToken.getRefreshToken());
			
			
		} catch (Exception e) {
			throw new BaseException(new ErrorMessage(com.volkankisa.exception.MessageType.USERNAME_OR_PASSWORD_INVALID,e.getMessage()));
		}
		
		
	}
	
	public boolean isValidRefreshToken(Date expiredDate) {
		return new Date().before(expiredDate);
	}

	@Override
	public AuthResponse refreshToken(RefreshTokenRequest input) {
		
		Optional<RefreshToken> optionalRefreshToken = refreshTokenRepository.findByRefreshToken(input.getRefreshToken());
		
		if (optionalRefreshToken.isEmpty()) {
			throw new BaseException(new ErrorMessage(com.volkankisa.exception.MessageType.REFRESH_TOKEN_NOT_FOUND,input.getRefreshToken()));
		}
		
		if (!isValidRefreshToken(optionalRefreshToken.get().getExpiredDate())) {
			throw new BaseException(new ErrorMessage(com.volkankisa.exception.MessageType.REFRESH_TOKEN_IS_EXPIRED,input.getRefreshToken()));
		}
		
		User user = optionalRefreshToken.get().getUser();	
		String accessToken = jwtService.generateToken(user);
		
		RefreshToken refreshToken = createRefreshToken(user);
		RefreshToken savedRefreshToken = refreshTokenRepository.save(refreshToken);
		
		
		return new AuthResponse(accessToken,savedRefreshToken.getRefreshToken());
	}

}
