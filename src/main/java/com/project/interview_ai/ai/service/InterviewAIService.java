package com.project.interview_ai.ai.service;

import com.project.interview_ai.interview.dto.GenerateInterviewResponse;
import com.project.interview_ai.interview.entity.Question;

import java.util.List;

public interface InterviewAIService {

    GenerateInterviewResponse generateInterview(String prompt);
}