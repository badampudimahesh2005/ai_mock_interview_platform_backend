package com.project.interview_ai.service;

import com.project.interview_ai.dto.user.ChangePasswordRequest;
import com.project.interview_ai.dto.user.UpdateProfileRequest;
import com.project.interview_ai.dto.user.UserResponse;
import org.springframework.security.core.Authentication;

public interface UserService {

    UserResponse updateProfile(String userId, UpdateProfileRequest request);
    void changePassword(String userId, ChangePasswordRequest request);
}
