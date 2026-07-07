package com.project.interview_ai.dto.user;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class UserResponse {

    private String id;

    private String name;

    private String email;

    private String role;

    private String profileImage;

    private String bio;

    private String targetRole;

    private List<String> skills;

    private Integer experienceYears;
}