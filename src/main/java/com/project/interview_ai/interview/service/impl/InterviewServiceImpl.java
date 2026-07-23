package com.project.interview_ai.interview.service.impl;

import com.project.interview_ai.ai.service.InterviewAIService;
import com.project.interview_ai.ai.service.ResumeAIService;
import com.project.interview_ai.exception.ResourceNotFoundException;
import com.project.interview_ai.interview.context.InterviewGenerationContext;
import com.project.interview_ai.interview.dto.GenerateInterviewRequest;
import com.project.interview_ai.interview.dto.GenerateInterviewResponse;
import com.project.interview_ai.interview.dto.InterviewResponse;
import com.project.interview_ai.interview.entity.Interview;
import com.project.interview_ai.interview.mapper.InterviewMapper;
import com.project.interview_ai.interview.prompt.InterviewPromptBuilder;
import com.project.interview_ai.interview.prompt.InterviewPromptFactory;
import com.project.interview_ai.interview.repository.InterviewRepository;
import com.project.interview_ai.interview.service.InterviewService;
import com.project.interview_ai.resume.analysis.entity.ResumeAnalysis;
import com.project.interview_ai.resume.analysis.repository.ResumeAnalysisRepository;
import com.project.interview_ai.resume.entity.Resume;
import com.project.interview_ai.resume.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InterviewServiceImpl implements InterviewService {

    private final InterviewRepository interviewRepository;

    private final ResumeRepository resumeRepository;

    private final ResumeAnalysisRepository analysisRepository;

    private final InterviewPromptFactory promptFactory;

    private final InterviewAIService interviewAIService;

    private final  InterviewMapper interviewMapper;

    @Override
    public InterviewResponse generateInterview(String userId, GenerateInterviewRequest request) {

        Resume resume = resumeRepository.findByUserId(userId)
                .orElseThrow(
                        () -> new ResourceNotFoundException("Resume not found")
                );
        ResumeAnalysis analysis = analysisRepository.findByResumeId(resume.getId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Resume analysis not found")
                );

        InterviewGenerationContext context = InterviewGenerationContext
                                                .builder()
                                                .request(request)
                                                .resume(resume)
                                                .analysis(analysis)
                                                .build();

        InterviewPromptBuilder builder = promptFactory.getBuilder(request.getMode());

        String prompt = builder.buildPrompt( context);

        GenerateInterviewResponse aiResponse = interviewAIService.generateInterview(prompt);

        Interview interview = interviewMapper.toEntity(userId, request, aiResponse);

        Interview saved = interviewRepository.save(interview);

        return interviewMapper.toResponse(saved);
    }

    @Override
    public List<InterviewResponse> getInterviews(String userId) {




        return List.of();
    }

    @Override
    public InterviewResponse getInterview(String interviewId, String userId) {
        return null;
    }

    @Override
    public void deleteInterview(String interviewId, String userId) {

    }
}