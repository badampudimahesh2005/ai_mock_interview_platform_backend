package com.project.interview_ai.interview.evaluation.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class SubmitInterviewRequest {

    @Valid
    @NotEmpty(message = "Answers cannot be empty.")
    private List<AnswerRequest> answers;

}