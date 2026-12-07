package com.securitydemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.securitydemo.dto.UserResponse;
import com.securitydemo.response.ResponseMessage;
import com.securitydemo.service.UserService;

import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.RequestParam;

@Slf4j
@RestController
public class UserController {

	@Autowired
	private UserService userService;
	
	@GetMapping("/public/hello")
	public ResponseEntity<String> hello() {
		return ResponseEntity.ok("Welcome!");
	}
	
	@GetMapping("/user/profile")
    public ResponseEntity<ResponseMessage> getUserProfile(Authentication authentication) {
		String email = authentication.getName();
		UserResponse userResponse = userService.getUserByEmail(email);
        return ResponseEntity.ok(new ResponseMessage(HttpStatus.OK.value(),
				HttpStatus.OK.name(), "Sucessfully User Detail Fetched", userResponse));
    }
	
	 @GetMapping("/admin/dashboard")
	    public ResponseEntity<?> getAdminDashboard() {
	        return ResponseEntity.ok("Welcome to Admin Dashboard");
	    }

	    @GetMapping("/admin/users")
	    public ResponseEntity<ResponseMessage> getAllUsers() {
	    	log.info("Entered to controller method");
	        List<UserResponse> allUser = userService.findAllUser();
	        log.info("All user response fetched from service class "+allUser);
	        return ResponseEntity.ok(new ResponseMessage(HttpStatus.OK.value(),
					HttpStatus.OK.name(), "Sucessfully User Details Fetched", allUser));
	    }
}
