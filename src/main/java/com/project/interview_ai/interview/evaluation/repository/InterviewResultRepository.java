package com.project.interview_ai.interview.evaluation.repository;

import com.project.interview_ai.interview.evaluation.entity.InterviewResult;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InterviewResultRepository
        extends MongoRepository<InterviewResult, String> {

    List<InterviewResult> findByUserId(String userId);

}