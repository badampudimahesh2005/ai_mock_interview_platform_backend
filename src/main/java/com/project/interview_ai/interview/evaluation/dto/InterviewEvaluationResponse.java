package com.project.interview_ai.interview.evaluation.dto;

import lombok.Data;

import java.util.List;

@Data
public class InterviewEvaluationResponse {

    private Integer overallScore;

    private String overallFeedback;

    private List<AnswerEvaluationResponse> answers;

}