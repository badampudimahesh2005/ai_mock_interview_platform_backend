package com.project.interview_ai.resume.analysis.repository;

import com.project.interview_ai.resume.analysis.entity.ResumeAnalysis;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ResumeAnalysisRepository
        extends MongoRepository<ResumeAnalysis, String> {

    Optional<ResumeAnalysis> findByResumeId(String resumeId);

    void deleteByResumeId(String resumeId);

}