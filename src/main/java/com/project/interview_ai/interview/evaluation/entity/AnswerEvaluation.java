package com.project.interview_ai.interview.evaluation.entity;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnswerEvaluation {

    private Integer questionOrder;

    private String question;

    private String answer;

    private Integer score;

    private String feedback;

    private String idealAnswer;

    private List<String> strengths;

    private List<String> improvements;

}