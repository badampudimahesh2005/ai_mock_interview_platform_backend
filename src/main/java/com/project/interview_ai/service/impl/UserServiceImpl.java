package com.project.interview_ai.service.impl;

import com.project.interview_ai.dto.user.UpdateProfileRequest;
import com.project.interview_ai.dto.user.UserResponse;
import com.project.interview_ai.entity.User;
import com.project.interview_ai.repository.UserRepository;
import com.project.interview_ai.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private  final UserRepository userRepository;

    @Override
    public UserResponse updateProfile(Authentication authentication, UpdateProfileRequest request) {

        User user = (User) authentication.getPrincipal();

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
}
