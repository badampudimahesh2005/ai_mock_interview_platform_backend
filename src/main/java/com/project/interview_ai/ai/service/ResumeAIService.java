package com.project.interview_ai.ai.service;

import com.project.interview_ai.resume.analysis.dto.ResumeAnalysisResponse;

public interface ResumeAIService {

    ResumeAnalysisResponse analyzeResume(String resumeText);

}