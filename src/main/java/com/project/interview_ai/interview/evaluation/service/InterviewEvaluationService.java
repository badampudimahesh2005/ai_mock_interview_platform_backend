package com.project.interview_ai.interview.evaluation.service;

import com.project.interview_ai.interview.evaluation.dto.InterviewEvaluationResponse;
import com.project.interview_ai.interview.evaluation.dto.SubmitInterviewRequest;

import java.util.List;

public interface InterviewEvaluationService {

    InterviewEvaluationResponse submitInterview(
            String interviewId,
            String userId,
            SubmitInterviewRequest request
    );

    List<InterviewEvaluationResponse> getResults(
            String userId
    );

    InterviewEvaluationResponse getResult(
            String id,
            String userId
    );

}