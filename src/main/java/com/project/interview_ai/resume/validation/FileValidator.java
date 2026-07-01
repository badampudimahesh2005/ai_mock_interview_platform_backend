package com.project.interview_ai.resume.validation;

import com.project.interview_ai.exception.InvalidFileException;
import org.springframework.web.multipart.MultipartFile;

public class FileValidator {

    private void validateResume(MultipartFile file) {

        if (file.isEmpty()) {
            throw new InvalidFileException("File is required");
        }

        if (!"application/pdf".equals(file.getContentType())) {
            throw new InvalidFileException("Only PDF files are allowed");
        }

        if (file.getSize() > 5 * 1024 * 1024) {
            throw new InvalidFileException("Maximum size is 5MB");
        }
    }
}
