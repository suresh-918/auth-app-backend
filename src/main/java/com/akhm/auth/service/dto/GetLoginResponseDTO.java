package com.akhm.auth.service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetLoginResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String token;
}
