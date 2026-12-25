package com.example.demo.service.impl;

import com.example.demo.dto.auth.AuthResponseDto;
import com.example.demo.dto.auth.LoginDto;
import com.example.demo.dto.auth.RegisterDto;
import com.example.demo.entity.User;
import com.example.demo.entity.enums.UserRole;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.AuthService;
import com.example.demo.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Optional<AuthResponseDto> register(RegisterDto registerDto) {
        if (userRepository.existsByEmail(registerDto.email())) {
            return Optional.empty();
        }

        User user = User.builder()
                .username(registerDto.username())
                .email(registerDto.email())
                .passwordHash(passwordEncoder.encode(registerDto.password()))
                .role(UserRole.CUSTOMER)
                .createdAt(Instant.now())
                .walletBalance(BigDecimal.valueOf(5000))
                .build();

        userRepository.save(user);

        return Optional.of(new AuthResponseDto(
                user.getUsername(),
                user.getEmail(),
                jwtService.generateToken(user),
                user.getRole().name(),
                user.getWalletBalance()
        ));
    }

    @Override
    public Optional<AuthResponseDto> login(LoginDto loginDto) {
        Optional<User> optionalUser = userRepository.findByEmail(loginDto.email());
        if (optionalUser.isEmpty()) {
            return Optional.empty();
        }

        User user = optionalUser.get();
        if (!passwordEncoder.matches(loginDto.password(), user.getPasswordHash())) {
            return Optional.empty();
        }

        return Optional.of(new AuthResponseDto(
                user.getUsername(),
                user.getEmail(),
                jwtService.generateToken(user),
                user.getRole().name(),
                user.getWalletBalance()
        ));
    }
}