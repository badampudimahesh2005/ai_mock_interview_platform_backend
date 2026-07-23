package com.project.interview_ai.interview.dto;

import com.project.interview_ai.interview.entity.Question;
import com.project.interview_ai.interview.enums.Difficulty;
import com.project.interview_ai.interview.enums.InterviewMode;
import com.project.interview_ai.interview.enums.InterviewStatus;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InterviewResponse {

    private String id;

    private String title;

    private InterviewMode mode;

    private String targetRole;

    private String company;

    private String topic;

    private InterviewStatus status;

    private Difficulty difficulty;

    private Integer numberOfQuestions;

    private List<Question> questions;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}