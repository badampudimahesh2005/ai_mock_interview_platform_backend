package com.project.interview_ai.interview.dto;

import com.project.interview_ai.interview.enums.Difficulty;
import com.project.interview_ai.interview.enums.InterviewMode;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GenerateInterviewRequest {

    @NotNull(message = "Interview mode is required")
    private InterviewMode mode;

    private String targetRole;

    private String company;

    private String topic;

    @NotNull(message = "Difficulty is required")
    private Difficulty difficulty;

    @NotNull(message = "Number of questions is required")
    @Min(value = 5, message = "Minimum 5 questions")
    @Max(value = 20, message = "Maximum 20 questions")
    private Integer numberOfQuestions;

}