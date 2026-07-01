package com.project.interview_ai.storage.service;

import com.project.interview_ai.storage.dto.FileUploadResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface StorageService {

    FileUploadResponse uploadFile(MultipartFile file, String folder) throws IOException;

    void deleteFile(String publicId) throws IOException;
}