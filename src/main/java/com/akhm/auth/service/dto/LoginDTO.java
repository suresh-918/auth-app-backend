package com.akhm.auth.service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginDTO {

	@NotBlank(message = "Email is required")
	@Email(message = "Email must be Valid")
	private String email;
	
	@NotBlank(message = "Pasword is required")
	private String password;
}
