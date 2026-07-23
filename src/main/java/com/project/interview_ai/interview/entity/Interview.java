package com.project.interview_ai.interview.entity;

import com.project.interview_ai.interview.enums.Difficulty;
import com.project.interview_ai.interview.enums.InterviewMode;
import com.project.interview_ai.interview.enums.InterviewStatus;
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
@Document(collection = "interviews")
public class Interview {

    @Id
    private String id;

    private String userId;

    private String title;

    private String targetRole;

    private String company;

    private String topic;

    private InterviewMode mode;

    private Difficulty difficulty;

    private Integer numberOfQuestions;

    private List<Question> questions;

    private InterviewStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}