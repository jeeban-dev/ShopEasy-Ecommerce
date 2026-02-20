package com.ecommerce.backend.service;


import com.ecommerce.backend.dto.AuthDto;

public interface AuthService {

    AuthDto.AuthResponse register(AuthDto.RegisterRequest request);

    AuthDto.AuthResponse login(AuthDto.LoginRequest request);
}

