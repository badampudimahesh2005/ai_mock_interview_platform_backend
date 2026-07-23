package com.project.interview_ai.user.controller;

import com.project.interview_ai.user.dto.ChangePasswordRequest;
import com.project.interview_ai.user.dto.UpdateProfileRequest;
import com.project.interview_ai.user.dto.UserResponse;
import com.project.interview_ai.user.entity.User;
import com.project.interview_ai.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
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
    public UserResponse updateProfile(Authentication authentication, @Valid @RequestBody UpdateProfileRequest request) {

        User currentUser = (User) authentication.getPrincipal();

        return userService.updateProfile(
                currentUser.getId(),
                request
        );
    }

    @PutMapping("/password")
    public ResponseEntity<String> changePassword(Authentication authentication, @Valid @RequestBody ChangePasswordRequest request) {

        User currentUser = (User) authentication.getPrincipal();

        userService.changePassword(currentUser.getId(), request);

        return ResponseEntity.ok("Password changed successfully");
    }
}