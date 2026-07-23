package com.project.interview_ai.resume.analysis.controller;

import com.project.interview_ai.user.entity.User;
import com.project.interview_ai.resume.analysis.dto.ResumeAnalysisResponse;
import com.project.interview_ai.resume.analysis.service.ResumeAnalysisService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resume/analysis")
@RequiredArgsConstructor
public class ResumeAnalysisController {

    private final ResumeAnalysisService resumeAnalysisService;

    @PostMapping
    public ResumeAnalysisResponse analyzeResume(Authentication authentication){

        User currentUser = (User) authentication.getPrincipal();

        return resumeAnalysisService.analyzeResume(
                currentUser.getId()
        );
    }

    @GetMapping
    public ResumeAnalysisResponse getAnalysis(Authentication authentication){

        User currentUser = (User) authentication.getPrincipal();

        return resumeAnalysisService.getAnalysis(
                currentUser.getId()
        );
    }

    @DeleteMapping
    public String deleteAnalysis(Authentication authentication){

        User currentUser = (User) authentication.getPrincipal();

        resumeAnalysisService.deleteAnalysis(
                currentUser.getId()
        );

        return "Analysis deleted successfully";
    }
}