package com.project.interview_ai.dto.auth;

import lombok.Data;

@Data
public class LoginRequest {

    private String email;

    private String password;
}