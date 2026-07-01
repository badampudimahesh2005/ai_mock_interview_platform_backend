package com.project.interview_ai.resume.repository;

import com.project.interview_ai.resume.entity.Resume;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ResumeRepository extends MongoRepository<Resume, String> {

    Optional<Resume> findByUserId(String userId);

    void deleteByUserId(String userId);

}