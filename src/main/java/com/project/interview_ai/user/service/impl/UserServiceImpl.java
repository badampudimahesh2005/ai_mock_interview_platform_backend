package com.project.interview_ai.service.impl;

import com.project.interview_ai.dto.user.ChangePasswordRequest;
import com.project.interview_ai.dto.user.UpdateProfileRequest;
import com.project.interview_ai.dto.user.UserResponse;
import com.project.interview_ai.entity.User;
import com.project.interview_ai.exception.InvalidCredentialsException;
import com.project.interview_ai.exception.ResourceNotFoundException;
import com.project.interview_ai.repository.RefreshTokenRepository;
import com.project.interview_ai.repository.UserRepository;
import com.project.interview_ai.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private  final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private  final RefreshTokenRepository refreshTokenRepository;

    @Override
    public UserResponse updateProfile(String userId, UpdateProfileRequest request) {

        User user = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User not found"));

        user.setBio(request.getBio());
        user.setTargetRole(request.getTargetRole());
        user.setSkills(request.getSkills());
        user.setExperienceYears(request.getExperienceYears());
        user.setUpdatedAt(LocalDateTime.now());

        userRepository.save(user);

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole().name())
                .profileImage(user.getProfileImage())
                .bio(user.getBio())
                .targetRole(user.getTargetRole())
                .skills(user.getSkills())
                .experienceYears(user.getExperienceYears())
                .build();
    }

    @Override
    public void changePassword(String userId, ChangePasswordRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        boolean matches = passwordEncoder.matches(request.getOldPassword(), user.getPassword());

        if (!matches) {
            throw new InvalidCredentialsException(
                    "Old password is incorrect"
            );
        }

        if (passwordEncoder.matches(request.getNewPassword(), user.getPassword())) {

            throw new InvalidCredentialsException(
                    "New password cannot be the same as the old password"
            );
        }

        user.setPassword(
                passwordEncoder.encode(
                        request.getNewPassword()
                )
        );

        user.setUpdatedAt(LocalDateTime.now());

        userRepository.save(user);

        refreshTokenRepository.deleteByUserId(userId);
    }
}
