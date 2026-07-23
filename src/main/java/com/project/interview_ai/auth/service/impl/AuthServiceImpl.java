package com.project.interview_ai.auth.service.impl;


import com.project.interview_ai.auth.dto.*;
import com.project.interview_ai.auth.entity.RefreshToken;
import com.project.interview_ai.user.entity.User;
import com.project.interview_ai.user.enums.Role;
import com.project.interview_ai.exception.InvalidCredentialsException;
import com.project.interview_ai.exception.UserAlreadyExistsException;
import com.project.interview_ai.auth.repository.RefreshTokenRepository;
import com.project.interview_ai.user.repository.UserRepository;
import com.project.interview_ai.auth.service.AuthService;
import com.project.interview_ai.auth.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor// Generates the constructor for final fields automatically
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;

    @Override
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException(
                    "Email already exists"
            );
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .role(Role.USER)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        User savedUser = userRepository.save(user);


        String accessToken =
                jwtService.generateAccessToken(
                        savedUser.getId(),
                        savedUser.getEmail(),
                        savedUser.getRole().name()
                );

        String refreshToken =
                jwtService.generateRefreshToken(
                        savedUser.getId()
                );

        RefreshToken refreshTokenEntity =
                RefreshToken.builder()
                        .token(refreshToken)
                        .userId(savedUser.getId())
                        .expiryDate(
                                LocalDateTime.now().plusDays(7)
                        )
                        .build();

        refreshTokenRepository.deleteByUserId(
                savedUser.getId()
        );

        refreshTokenRepository.save(
                refreshTokenEntity
        );

        return AuthResponse.builder()
                .message("User registered  successful")
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }


    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(
                        () -> new RuntimeException("User not found")
                );

        boolean isPasswordValid =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if (!isPasswordValid) {
            throw new InvalidCredentialsException(
                    "Invalid credentials"
            );
        }

        String accessToken =
                jwtService.generateAccessToken(
                        user.getId(),
                        user.getEmail(),
                        user.getRole().name()
                );

        String refreshToken =
                jwtService.generateRefreshToken(
                        user.getId()
                );

        RefreshToken refreshTokenEntity =
                RefreshToken.builder()
                        .token(refreshToken)
                        .userId(user.getId())
                        .expiryDate(
                                LocalDateTime.now().plusDays(7)
                        )
                        .build();

        refreshTokenRepository.deleteByUserId(
                user.getId()
        );

        refreshTokenRepository.save(
                refreshTokenEntity
        );

        return AuthResponse.builder()
                .message("Login successful")
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    @Override
    public AuthResponse refreshToken(RefreshTokenRequest request) {

        RefreshToken storedToken = refreshTokenRepository.findByToken(request.getRefreshToken())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid refresh token"));

        if (storedToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            refreshTokenRepository.delete(storedToken);
            throw new InvalidCredentialsException("Refresh token expired");
        }

        User user = userRepository
                        .findById(storedToken.getUserId())
                        .orElseThrow(() -> new RuntimeException("User not found"));

        String newAccessToken =
                jwtService.generateAccessToken(
                        user.getId(),
                        user.getEmail(),
                        user.getRole().name()
                );

        return AuthResponse.builder()
                .message("Token refreshed")
                .accessToken(newAccessToken)
                .refreshToken(request.getRefreshToken())
                .build();
    }


    @Override
    public void logout(LogoutRequest request) {

        RefreshToken refreshToken = refreshTokenRepository
                        .findByToken(request.getRefreshToken())
                        .orElseThrow(
                                () -> new InvalidCredentialsException("Invalid refresh token")
                        );

        refreshTokenRepository.delete(refreshToken);
    }
}