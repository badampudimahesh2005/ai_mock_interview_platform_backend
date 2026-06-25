package com.project.interview_ai.service;

import com.project.interview_ai.dto.user.UpdateProfileRequest;
import com.project.interview_ai.dto.user.UserResponse;
import org.springframework.security.core.Authentication;

public interface UserService {

    UserResponse updateProfile(Authentication authentication, UpdateProfileRequest request);

}
