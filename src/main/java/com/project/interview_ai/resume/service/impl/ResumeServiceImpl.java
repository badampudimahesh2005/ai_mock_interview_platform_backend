package com.project.interview_ai.resume.service.impl;

import com.project.interview_ai.exception.InvalidFileException;
import com.project.interview_ai.exception.ResourceNotFoundException;
import com.project.interview_ai.resume.dto.ResumeResponse;
import com.project.interview_ai.resume.entity.Resume;
import com.project.interview_ai.resume.extractor.ResumeTextExtractor;
import com.project.interview_ai.resume.mapper.ResumeMapper;
import com.project.interview_ai.resume.repository.ResumeRepository;
import com.project.interview_ai.resume.service.ResumeService;
import com.project.interview_ai.storage.constants.CloudinaryFolders;
import com.project.interview_ai.storage.dto.FileUploadResponse;
import com.project.interview_ai.storage.service.StorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;
    private final StorageService storageService;
    private final ResumeTextExtractor resumeTextExtractor;

    @Override
    public ResumeResponse uploadResume(String userId, MultipartFile file) throws IOException {

        validateResume(file);

        deleteExistingResume(userId);

        FileUploadResponse uploaded =
                storageService.uploadFile(
                        file,
                        CloudinaryFolders.RESUMES
                );

        String extractedText = resumeTextExtractor.extractText(file);

        Resume resume = saveResume(userId, uploaded, extractedText);

        return ResumeMapper.toResponse(resume);
    }

    @Override
    public ResumeResponse getResume(String userId) {

        Resume resume = resumeRepository.findByUserId(userId)
                        .orElseThrow(
                                () ->
                                        new ResourceNotFoundException(
                                                "Resume not found"
                                        )
                        );

        return ResumeMapper.toResponse(
                resume
        );

    }

    @Override
    public void deleteResume(String userId) throws IOException {

        Resume resume = resumeRepository.findByUserId(userId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException("Resume not found")
                        );

        storageService.deleteFile(
                resume.getPublicId()
        );

        resumeRepository.delete(
                resume
        );

    }



    private void validateResume(
            MultipartFile file
    ) {

        if(file.isEmpty()){

            throw new InvalidFileException(
                    "File is required"
            );
        }

        if(!"application/pdf".equals(file.getContentType())){

            throw new InvalidFileException(
                    "Only PDF files are allowed"
            );
        }

        if(file.getSize() > 5 * 1024 * 1024){

            throw new InvalidFileException(
                    "Maximum file size is 5 MB"
            );
        }

    }

    private void deleteExistingResume(String userId) throws IOException {

        Optional<Resume> existingResume =
                resumeRepository.findByUserId(userId);

        if(existingResume.isPresent()){

            storageService.deleteFile(
                    existingResume.get().getPublicId()
            );

            resumeRepository.delete(
                    existingResume.get()
            );
        }

    }

    private Resume saveResume(String userId, FileUploadResponse uploaded, String extractedText){

        Resume resume =
                Resume.builder()
                        .userId(userId)
                        .resumeUrl(uploaded.getUrl())
                        .publicId(uploaded.getPublicId())
                        .extractedText(extractedText)
                        .uploadedAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .build();

        return resumeRepository.save(resume);

    }

}