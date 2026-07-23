package com.project.interview_ai.interview.entity;

import com.project.interview_ai.interview.enums.Difficulty;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Question {

    private Integer order;

    private String question;

    private String category;

    private Difficulty difficulty;

}