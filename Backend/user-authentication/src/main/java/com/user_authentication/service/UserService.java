package com.user_authentication.service;

import org.springframework.stereotype.Service;

import com.user_authentication.DTO.LoginRequest;
import com.user_authentication.DTO.UpdateUserRequest;
import com.user_authentication.DTO.UserRegistrationRequest;
import com.user_authentication.DTO.UserResponse;

import jakarta.validation.Valid;


public interface UserService {
	
	UserResponse registerUser(UserRegistrationRequest request);
	
	String login(LoginRequest request);
	
	UserResponse getUserById(Long id);

	UserResponse updateUser(Long id, @Valid UpdateUserRequest request);
	
	
	

}
