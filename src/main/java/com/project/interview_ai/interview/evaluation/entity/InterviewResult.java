package com.project.interview_ai.interview.evaluation.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "interview_results")
public class InterviewResult {

    @Id
    private String id;

    private String interviewId;

    private String userId;

    private Integer overallScore;

    private String overallFeedback;

    private List<AnswerEvaluation> answers;

    private LocalDateTime submittedAt;

}