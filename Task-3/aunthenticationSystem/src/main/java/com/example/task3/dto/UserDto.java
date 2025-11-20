package com.example.task3.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserDto {

    @Email(message = "Email Should be Valid")
    private String email;

    @NotBlank(message = "Password Must")
    private String password;
}
