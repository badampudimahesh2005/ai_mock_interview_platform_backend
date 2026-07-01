package com.project.interview_ai.resume.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumeResponse {

    private String id;

    private String resumeUrl;

    private LocalDateTime uploadedAt;

}