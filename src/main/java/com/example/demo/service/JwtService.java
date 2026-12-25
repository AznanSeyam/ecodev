package com.example.demo.service;

import com.example.demo.entity.User;
import io.jsonwebtoken.Claims;

public interface JwtService {
    String generateToken(User user);
    Claims extractAllClaims(String token);
    boolean isTokenValid(String token);
}