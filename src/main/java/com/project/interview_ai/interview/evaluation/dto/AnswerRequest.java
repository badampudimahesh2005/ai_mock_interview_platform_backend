package com.project.interview_ai.interview.evaluation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AnswerRequest {

    @NotNull(message = "Question order is required.")
    private Integer questionOrder;

    @NotBlank(message = "Answer cannot be blank.")
    private String answer;

}