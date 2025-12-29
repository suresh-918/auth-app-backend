package com.akhm.auth.service;

import com.akhm.auth.service.dto.GetLoginResponseDTO;
import com.akhm.auth.service.dto.LoginDTO;
import com.akhm.auth.service.dto.RegisterDTO;

public interface UserService {

	void register(RegisterDTO registerDTO);
	GetLoginResponseDTO login(LoginDTO loginDTO);
}
