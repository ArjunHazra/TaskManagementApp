package com.example.demo.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank(message = "username required")
    private String username;
    @Email
    @NotBlank(message = "email required")
    private String email;
    @NotBlank(message ="password required")
    @Size(min = 6)
    private String password;

}
