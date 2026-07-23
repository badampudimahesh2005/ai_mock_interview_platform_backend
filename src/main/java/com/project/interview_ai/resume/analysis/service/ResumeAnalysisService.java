package com.project.interview_ai.resume.analysis.service;

import com.project.interview_ai.resume.analysis.dto.ResumeAnalysisResponse;

public interface ResumeAnalysisService {

    ResumeAnalysisResponse analyzeResume(String userId);

    ResumeAnalysisResponse getAnalysis(String userId);

    void deleteAnalysis(String userId);

}