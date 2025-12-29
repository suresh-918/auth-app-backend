package com.akhm.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.akhm.auth.service.LogoutService;
import com.akhm.auth.service.UserService;
import com.akhm.auth.service.dto.GetLoginResponseDTO;
import com.akhm.auth.service.dto.LoginDTO;
import com.akhm.auth.service.dto.RegisterDTO;

@RestController
@RequestMapping("/api/auth")
public class UserController {

	private final UserService userService;
	private final LogoutService logoutService;

	public UserController(UserService userService, LogoutService logoutService) {
		super();
		this.userService = userService;
		this.logoutService = logoutService;
	}
	
	@PostMapping("/register")
	public ResponseEntity<Void> createUser(@RequestBody RegisterDTO registerDTO){
		userService.register(registerDTO);
		return new ResponseEntity<>(HttpStatus.CREATED);
	}
	
	@PostMapping("/login")
	public ResponseEntity<GetLoginResponseDTO> loginUser(@RequestBody LoginDTO loginDTO){
		GetLoginResponseDTO response = userService.login(loginDTO);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@PostMapping("/logout")
	public ResponseEntity<String> logoutUser(@RequestHeader("Authorization") String authHeader) {
	    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
	        return ResponseEntity.badRequest().body("Invalid Authorization header");
	    }

	    String token = authHeader.substring(7); // remove "Bearer "
	    logoutService.logoutToken(token);

	    return ResponseEntity.ok("Logged out successfully");
	}
}
