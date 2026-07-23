package com.project.interview_ai.resume.controller;

import com.project.interview_ai.user.entity.User;
import com.project.interview_ai.resume.dto.ResumeResponse;
import com.project.interview_ai.resume.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/resume")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    @PostMapping("/upload")
    public ResumeResponse uploadResume(
            Authentication authentication,
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        User currentUser =
                (User) authentication.getPrincipal();

        return resumeService.uploadResume(
                currentUser.getId(),
                file
        );
    }

    @GetMapping
    public ResumeResponse getResume(
            Authentication authentication
    ){

        User currentUser =
                (User) authentication.getPrincipal();

        return resumeService.getResume(
                currentUser.getId()
        );
    }

    @DeleteMapping
    public String deleteResume(
            Authentication authentication
    ) throws IOException {

        User currentUser =
                (User) authentication.getPrincipal();

        resumeService.deleteResume(
                currentUser.getId()
        );

        return "Resume deleted successfully";
    }

}