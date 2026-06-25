package com.project.interview_ai.controller;

import com.project.interview_ai.dto.user.UpdateProfileRequest;
import com.project.interview_ai.dto.user.UserResponse;
import com.project.interview_ai.entity.User;
import com.project.interview_ai.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public UserResponse getCurrentUser(Authentication authentication) {

        User user =
                (User) authentication.getPrincipal();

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

    @PutMapping("/profile")
    public UserResponse updateProfile(
            Authentication authentication,
            @RequestBody UpdateProfileRequest request
    ) {

        return userService.updateProfile(authentication, request);
    }
}