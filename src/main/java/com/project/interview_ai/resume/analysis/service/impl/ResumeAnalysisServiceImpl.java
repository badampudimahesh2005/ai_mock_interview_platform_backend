package com.project.interview_ai.resume.analysis.service.impl;

import com.project.interview_ai.ai.service.ResumeAIService;
import com.project.interview_ai.exception.ResourceNotFoundException;
import com.project.interview_ai.resume.analysis.dto.ResumeAnalysisResponse;
import com.project.interview_ai.resume.analysis.entity.ResumeAnalysis;
import com.project.interview_ai.resume.analysis.repository.ResumeAnalysisRepository;
import com.project.interview_ai.resume.analysis.service.ResumeAnalysisService;
import com.project.interview_ai.resume.entity.Resume;
import com.project.interview_ai.resume.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ResumeAnalysisServiceImpl implements ResumeAnalysisService {

    private final ResumeRepository resumeRepository;

    private final ResumeAnalysisRepository resumeAnalysisRepository;

    private final ResumeAIService resumeAiService;


    @Override
    public ResumeAnalysisResponse analyzeResume(String userId){

        Resume resume = resumeRepository.findByUserId(userId)
                        .orElseThrow(
                                () ->
                                        new ResourceNotFoundException("Resume not found")
                        );

        ResumeAnalysisResponse response = resumeAiService.analyzeResume(resume.getExtractedText());

        saveAnalysis(
                resume.getId(),
                response
        );

        return response;

    }

    private void saveAnalysis(String resumeId, ResumeAnalysisResponse response){

        resumeAnalysisRepository.deleteByResumeId(
                        resumeId
                );

        ResumeAnalysis analysis = ResumeAnalysis.builder()
                        .resumeId(resumeId)
                        .atsScore(response.getAtsScore())
                        .strengths(response.getStrengths())
                        .weaknesses(response.getWeaknesses())
                        .missingSkills(response.getMissingSkills())
                        .suggestions(response.getSuggestions())
                        .aiModel("gemini-2.5-flash")
                        .promptVersion("v1")
                        .analyzedAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .build();

        resumeAnalysisRepository.save(analysis);

    }

    @Override
    public ResumeAnalysisResponse getAnalysis(String userId){

        Resume resume = resumeRepository.findByUserId(userId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException("Resume not found")
                        );

        ResumeAnalysis analysis = resumeAnalysisRepository
                        .findByResumeId(resume.getId())
                        .orElseThrow(
                                () -> new ResourceNotFoundException("Analysis not found")
                        );

        return ResumeAnalysisResponse.builder()
                .atsScore(analysis.getAtsScore())
                .strengths(analysis.getStrengths())
                .weaknesses(analysis.getWeaknesses())
                .missingSkills(analysis.getMissingSkills())
                .suggestions(analysis.getSuggestions())
                .build();

    }

    @Override
    public void deleteAnalysis(String userId){

        Resume resume = resumeRepository.findByUserId(userId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException("Resume not found")
                        );

        resumeAnalysisRepository.deleteByResumeId(resume.getId());

    }

}