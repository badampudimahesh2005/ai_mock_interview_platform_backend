package com.project.interview_ai.user.dto;

import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateProfileRequest {

    @Size(max = 500)
    private String bio;

    private String targetRole;

    private List<String> skills;

    private Integer experienceYears;
}