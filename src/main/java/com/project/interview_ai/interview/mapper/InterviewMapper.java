package com.project.interview_ai.interview.mapper;

import com.project.interview_ai.interview.dto.GenerateInterviewRequest;
import com.project.interview_ai.interview.dto.GenerateInterviewResponse;
import com.project.interview_ai.interview.dto.InterviewResponse;
import com.project.interview_ai.interview.entity.Interview;
import com.project.interview_ai.interview.enums.InterviewStatus;
import org.springframework.stereotype.Component;


import java.time.LocalDateTime;

@Component
public class InterviewMapper {

    public Interview toEntity(
            String userId,
            GenerateInterviewRequest request,
            GenerateInterviewResponse response
    ) {

        return Interview.builder()
                .userId(userId)
                .title(response.getTitle())
                .targetRole(request.getTargetRole())
                .company(request.getCompany())
                .topic(request.getTopic())
                .mode(request.getMode())
                .difficulty(request.getDifficulty())
                .numberOfQuestions(request.getNumberOfQuestions())
                .questions(response.getQuestions())
                .status(InterviewStatus.CREATED)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    public InterviewResponse toResponse(
            Interview interview
    ) {

        return InterviewResponse.builder()
                .id(interview.getId())
                .title(interview.getTitle())
                .mode(interview.getMode())
                .targetRole(interview.getTargetRole())
                .company(interview.getCompany())
                .topic(interview.getTopic())
                .difficulty(interview.getDifficulty())
                .numberOfQuestions(interview.getNumberOfQuestions())
                .status(interview.getStatus())
                .questions(interview.getQuestions())
                .createdAt(interview.getCreatedAt())
                .build();

    }

}