package com.securitydemo.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.securitydemo.dto.UserResponse;
import com.securitydemo.entity.User;
import com.securitydemo.repository.UserRepository;

@Service
public class UserService {

	private static Logger log= LoggerFactory.getLogger(UserService.class);
	@Autowired
	private UserRepository userRepository;
	
	public UserResponse getUserByEmail(String email) {
		User user = userRepository.findByEmail(email).get();
		return convertToUserResponse(user);
	}

	public List<UserResponse> findAllUser() {
		log.info("Entered into service to find all users");
		List<User> all = userRepository.findAll();
		log.info("Fetched all users"+ all);
		return all.stream().map(u->convertToUserResponse(u)).toList();
		
	}

	private UserResponse convertToUserResponse(User user) {
		log.info("Entered to user response method");
		UserResponse response = new UserResponse();
		response.setId(user.getId());
		response.setName(user.getName());
		response.setEmail(user.getEmail());
		response.setRole(user.getRole().name());
		log.info("User converted to UserResponse "+response);
		return response;
	}
}
