package com.project.userMicroservice.dto;

import com.project.userMicroservice.model.role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class authResponseDto {
    private Long id;
    private String username;
    private String email;
    private role role;
    private String token;
}
