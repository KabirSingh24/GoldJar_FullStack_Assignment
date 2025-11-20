package com.example.task3.dto;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponseDto {
    private String email;
    private String password;
    private String token;
}
