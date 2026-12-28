package com.example.demo.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;

@Getter
public class SignupRequest {

    @NotBlank @Email
    private String email;

    @NotBlank @Size(min = 4, max = 8)
    private String password;

    @NotBlank @Size(max = 50)
    private String name;

}
