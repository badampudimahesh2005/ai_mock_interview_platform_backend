package com.project.interview_ai.resume.extractor;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ResumeTextExtractor {

    String extractText(MultipartFile file) throws IOException;

}