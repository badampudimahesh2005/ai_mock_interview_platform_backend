package com.project.interview_ai.service;

public interface JwtService {

    String generateToken(String userId, String email, String role);

    String extractUserId(String token);

    boolean isTokenValid(String token);
}