package com.project.interview_ai.user.service;

import com.project.interview_ai.user.dto.ChangePasswordRequest;
import com.project.interview_ai.user.dto.UpdateProfileRequest;
import com.project.interview_ai.user.dto.UserResponse;

public interface UserService {

    UserResponse updateProfile(String userId, UpdateProfileRequest request);
    void changePassword(String userId, ChangePasswordRequest request);
}
