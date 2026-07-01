package com.project.interview_ai.resume.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "resumes")
public class Resume {

    @Id
    private String id;

    private String userId;

    private String resumeUrl;

    private String publicId;

    // Will be used later by Gemini
    private String extractedText;

    private LocalDateTime uploadedAt;

    private LocalDateTime updatedAt;

}