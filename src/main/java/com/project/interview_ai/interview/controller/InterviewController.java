package com.project.interview_ai.interview.controller;

import com.project.interview_ai.interview.dto.GenerateInterviewRequest;
import com.project.interview_ai.interview.dto.InterviewResponse;
import com.project.interview_ai.interview.service.InterviewService;
import com.project.interview_ai.user.entity.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interviews")
@RequiredArgsConstructor
public class InterviewController {

    private final InterviewService interviewService;

    @PostMapping
    public InterviewResponse generateInterview(Authentication authentication, @RequestBody @Valid GenerateInterviewRequest request){

        User currentUser = (User) authentication.getPrincipal();

        return interviewService.generateInterview(currentUser.getId(), request);

    }

    @GetMapping
    public List<InterviewResponse> getInterviews(Authentication authentication){

        User currentUser = (User) authentication.getPrincipal();

        return interviewService.getInterviews(
                currentUser.getId()
        );

    }

    @GetMapping("/{id}")
    public InterviewResponse getInterview(Authentication authentication, @PathVariable String id){

        User currentUser = (User) authentication.getPrincipal();

        return interviewService.getInterview(
                id,
                currentUser.getId()
        );

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInterview(Authentication authentication, @PathVariable String id){

        User currentUser =
                (User) authentication.getPrincipal();

        interviewService.deleteInterview(
                id,
                currentUser.getId()
        );

        return ResponseEntity.ok(
                "Interview deleted successfully"
        );

    }

}