package com.project.interview_ai.auth.service;

public interface JwtService {

    String generateAccessToken(String userId, String email, String role);
    String generateRefreshToken(
            String userId
    );

    String extractUserId(String token);

    boolean isTokenValid(String token);
}