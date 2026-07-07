package com.project.interview_ai.dto.auth;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {

    private String message;

    private String accessToken;

    private String refreshToken;
}