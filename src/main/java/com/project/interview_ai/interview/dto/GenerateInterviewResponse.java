package com.project.interview_ai.interview.dto;

import com.project.interview_ai.interview.entity.Question;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GenerateInterviewResponse {

    private String title;

    private List<Question> questions;

}