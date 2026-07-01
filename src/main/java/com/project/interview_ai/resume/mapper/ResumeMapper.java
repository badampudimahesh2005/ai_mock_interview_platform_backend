package com.project.interview_ai.resume.mapper;

import com.project.interview_ai.resume.dto.ResumeResponse;
import com.project.interview_ai.resume.entity.Resume;

public class ResumeMapper {

    private ResumeMapper() {
    }

    public static ResumeResponse toResponse(
            Resume resume
    ) {

        return ResumeResponse.builder()
                .id(resume.getId())
                .resumeUrl(resume.getResumeUrl())
                .uploadedAt(resume.getUploadedAt())
                .build();
    }
}