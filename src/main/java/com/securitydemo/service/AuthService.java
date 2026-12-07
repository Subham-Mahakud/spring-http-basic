package com.securitydemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.securitydemo.dto.RegisterRequest;
import com.securitydemo.dto.UserResponse;
import com.securitydemo.entity.User;
import com.securitydemo.enums.Role;
import com.securitydemo.repository.UserRepository;

@Service
public class AuthService {

	@Autowired
	private PasswordEncoder encoder;
	
	@Autowired
	private UserRepository userRepository;
	
	public UserResponse registration(RegisterRequest request) {
		boolean isExiexists = userRepository.existsByEmail(request.getEmail());
		if(isExiexists) {
			throw new IllegalArgumentException("Email already registered");
		}
		else {
			User user = new User();
			user.setName(request.getName());
			user.setRole(Role.USER);
			user.setEmail(request.getEmail());
			user.setPassword(encoder.encode(request.getPassword()));
			
			user=userRepository.save(user);
			
			UserResponse response = new UserResponse();
			response.setId(user.getId());
			response.setName(user.getName());
			response.setEmail(user.getEmail());
			response.setRole(user.getRole().name());
		
			return response;
		}
	}
}
