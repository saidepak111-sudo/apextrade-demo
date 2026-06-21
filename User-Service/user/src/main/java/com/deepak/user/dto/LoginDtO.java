package com.deepak.user.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginDtO {
@NotBlank(message = "Username or Email is required")
private String userId;
@NotBlank(message = "Password is required")
private String password;
}