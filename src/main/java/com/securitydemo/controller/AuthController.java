package com.securitydemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.securitydemo.dto.RegisterRequest;
import com.securitydemo.dto.UserResponse;
import com.securitydemo.response.ResponseMessage;
import com.securitydemo.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private AuthService authService;

	@PostMapping("/register")
	public ResponseEntity<ResponseMessage> registerUser(@RequestBody RegisterRequest request) {

		UserResponse response = authService.registration(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpStatus.CREATED.value(),
				HttpStatus.CREATED.name(), "Registration Sucessfully", response));
	}

}
