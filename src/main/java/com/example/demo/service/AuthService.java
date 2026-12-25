package com.example.demo.service;

import com.example.demo.dto.auth.AuthResponseDto;
import com.example.demo.dto.auth.LoginDto;
import com.example.demo.dto.auth.RegisterDto;
import java.util.Optional;

public interface AuthService {
    Optional<AuthResponseDto> register(RegisterDto registerDto);
    Optional<AuthResponseDto> login(LoginDto loginDto);
}