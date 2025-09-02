package com.user_authentication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user_authentication.DTO.LoginRequest;
import com.user_authentication.DTO.UpdateUserRequest;
import com.user_authentication.DTO.UserRegistrationRequest;
import com.user_authentication.DTO.UserResponse;
import com.user_authentication.service.UserService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "http://localhost:4200") // Allow Angular requests during dev
@RequestMapping("api/users")
public class UserController {
	
	@Autowired
	private  UserService userService;
	
	
	 
	 @PostMapping("/register")
	 public ResponseEntity<UserResponse> register(@Valid @RequestBody UserRegistrationRequest request) {
		 UserResponse response = userService.registerUser(request);
		 return ResponseEntity.ok(response);
	 }
	 
	 @PostMapping("/login")
	 public ResponseEntity<String> login(@Valid @RequestBody LoginRequest request) {
	     String result = userService.login(request);
	     return ResponseEntity.ok(result); 
	 }
	 
	 
	 @GetMapping("/{id}")
	 public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
		 UserResponse response = userService.getUserById(id);
		 return ResponseEntity.ok(response);
	 }
	 
	 @PutMapping("/{id}")
	    public ResponseEntity<UserResponse> updateUser(@PathVariable Long id,@Valid @RequestBody UpdateUserRequest request) {
	        UserResponse response = userService.updateUser(id, request);
	        return ResponseEntity.ok(response);
	    }

}
