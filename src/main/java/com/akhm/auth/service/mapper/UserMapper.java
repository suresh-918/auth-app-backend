package com.akhm.auth.service.mapper;

import org.springframework.stereotype.Component;

import com.akhm.auth.entity.User;
import com.akhm.auth.service.dto.GetLoginResponseDTO;
import com.akhm.auth.service.dto.LoginDTO;
import com.akhm.auth.service.dto.RegisterDTO;

@Component
public class UserMapper {

	public User toEntity(RegisterDTO registerDTO) {
		if(registerDTO == null) {
			return null;
		}
		User user = new User();
		user.setName(registerDTO.getName());
		user.setEmail(registerDTO.getEmail());
		user.setPassword(registerDTO.getPassword());
		return user;
	}
	
	public User toEntityLogin(LoginDTO loginDTO) {
		if(loginDTO == null) {
			return null;
		}
		User user = new User();
		user.setEmail(loginDTO.getEmail());
		user.setPassword(loginDTO.getPassword());
		return user;
	}
	
	public GetLoginResponseDTO toLoginResponse(User user, String token) {
        if (user == null) {
            return null;
        }

        GetLoginResponseDTO response = new GetLoginResponseDTO();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setToken(token);
        return response;
    }
	
}
