package com.project.interview_ai.ai.service.impl;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.project.interview_ai.ai.service.InterviewAIService;
import com.project.interview_ai.exception.AIProcessingException;
import com.project.interview_ai.interview.dto.GenerateInterviewResponse;

import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;


@Slf4j
@Service
@RequiredArgsConstructor
public class GeminiInterviewAIService implements InterviewAIService {


    private final Client geminiClient;

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

//    @Value("${gemini.model}")
//    private String model;

    @Override
    public GenerateInterviewResponse generateInterview(String prompt) {

        try {

            GenerateContentConfig config = GenerateContentConfig.builder()
                            .responseMimeType("application/json")
                            .build();

            String json = geminiClient.models
                    .generateContent(
                            "gemini-2.5-flash",
                                    prompt,
                                    config
                            )
                            .text();

            return OBJECT_MAPPER.readValue(
                    json,
                    GenerateInterviewResponse.class
            );

        } catch (Exception ex) {

            log.error(
                    "Interview generation failed",
                    ex
            );

            throw new AIProcessingException(
                    "Unable to generate interview."
            );

        }

    }

}