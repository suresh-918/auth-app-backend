package com.akhm.auth.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.akhm.auth.entity.User;
import com.akhm.auth.entity.repository.UserRepository;
import com.akhm.auth.exception.BadRequestException;
import com.akhm.auth.exception.InvalidCredentialsException;
import com.akhm.auth.exception.ResourceNotFoundException;
import com.akhm.auth.service.UserService;
import com.akhm.auth.service.dto.GetLoginResponseDTO;
import com.akhm.auth.service.dto.LoginDTO;
import com.akhm.auth.service.dto.RegisterDTO;
import com.akhm.auth.service.mapper.UserMapper;
import com.akhm.auth.util.JWTutil;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserMapper userMapper;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private JWTutil jwtUtil;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public void register(RegisterDTO registerDTO) {
		if (registerDTO == null) {
			throw new BadRequestException("Register data is missing");
		}

		// Check if user with same email exists
		if (userRepository.existsByEmail(registerDTO.getEmail())) {
			throw new BadRequestException("Email is already registered");
		}

		User user = userMapper.toEntity(registerDTO);

		// Encode password using BCrypt
		user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));

		userRepository.save(user);
	}

	@Override
	public GetLoginResponseDTO login(LoginDTO loginDTO) {
		if (loginDTO == null) {
			throw new BadRequestException("Login data is missing");
		}

		User user = userRepository.findByEmail(loginDTO.getEmail())
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));

		// Match password with BCrypt
		if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
			throw new InvalidCredentialsException("Invalid email or password");
		}

		// Generate JWT token
		String token = jwtUtil.generateToken(user.getEmail());

		return userMapper.toLoginResponse(user, token);
	}
}
