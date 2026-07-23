package com.project.interview_ai.interview.context;

import com.project.interview_ai.interview.dto.GenerateInterviewRequest;
import com.project.interview_ai.resume.analysis.entity.ResumeAnalysis;
import com.project.interview_ai.resume.entity.Resume;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class InterviewGenerationContext {

    private GenerateInterviewRequest request;

    private Resume resume;

    private ResumeAnalysis analysis;

}