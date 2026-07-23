package com.project.interview_ai.interview.service;

import com.project.interview_ai.interview.dto.GenerateInterviewRequest;
import com.project.interview_ai.interview.dto.InterviewResponse;

import java.util.List;

public interface InterviewService {

    InterviewResponse generateInterview(String userId, GenerateInterviewRequest request);

    List<InterviewResponse> getInterviews(String userId);

    InterviewResponse getInterview(String interviewId, String userId);

    void deleteInterview(String interviewId, String userId);

}