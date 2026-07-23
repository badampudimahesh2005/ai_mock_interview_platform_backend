package com.project.interview_ai.interview.prompt;

import com.project.interview_ai.interview.context.InterviewGenerationContext;
import com.project.interview_ai.interview.dto.GenerateInterviewRequest;
import com.project.interview_ai.interview.enums.InterviewMode;
import com.project.interview_ai.resume.analysis.entity.ResumeAnalysis;
import com.project.interview_ai.resume.entity.Resume;

public interface InterviewPromptBuilder {

    InterviewMode getMode();

    String buildPrompt(InterviewGenerationContext context);

}