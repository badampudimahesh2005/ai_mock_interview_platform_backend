package com.project.interview_ai.interview.repository;

import com.project.interview_ai.interview.entity.Interview;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface InterviewRepository extends MongoRepository<Interview,String>{

    List<Interview> findByUserIdOrderByCreatedAtDesc(String userId);

}