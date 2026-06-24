package com.project.interview_ai.service;

import com.project.interview_ai.dto.auth.AuthResponse;
import com.project.interview_ai.dto.auth.LoginRequest;
import com.project.interview_ai.dto.auth.RefreshTokenRequest;
import com.project.interview_ai.dto.auth.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse refreshToken(RefreshTokenRequest request);
}