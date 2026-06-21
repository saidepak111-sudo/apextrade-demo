package com.deepak.user.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.deepak.user.Service.UserService;
import com.deepak.user.dto.JwtAuthResponse;
import com.deepak.user.dto.LoginDtO;
import com.deepak.user.dto.UserDto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
  private final UserService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @Valid @RequestBody UserDto registerDto) {

        return new ResponseEntity<>(
                authService.saveUser(registerDto),
                HttpStatus.CREATED
        );
    }

    @PostMapping("/login")
    public ResponseEntity<JwtAuthResponse> login(
            @Valid @RequestBody LoginDtO loginDto) {

        String token = authService.login(loginDto);

        JwtAuthResponse jwtAuthResponse =
                new JwtAuthResponse(token);

        return ResponseEntity.ok(jwtAuthResponse);
    }
}