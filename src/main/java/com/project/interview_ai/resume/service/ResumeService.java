package com.project.interview_ai.resume.service;

import com.project.interview_ai.resume.dto.ResumeResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ResumeService {

    ResumeResponse uploadResume(String userId, MultipartFile file) throws IOException;

    ResumeResponse getResume(String userId);

    void deleteResume(String userId) throws IOException;
}