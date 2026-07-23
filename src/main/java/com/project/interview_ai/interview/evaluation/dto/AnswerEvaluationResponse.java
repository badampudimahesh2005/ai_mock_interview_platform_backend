package com.project.interview_ai.interview.evaluation.dto;

import lombok.Data;

import java.util.List;

@Data
public class AnswerEvaluationResponse {

    private Integer questionOrder;

    private Integer score;

    private String feedback;

    private String idealAnswer;

    private List<String> strengths;

    private List<String> improvements;

}