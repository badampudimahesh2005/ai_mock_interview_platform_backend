package com.project.interview_ai.ai.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.project.interview_ai.ai.prompt.ResumePromptBuilder;
import com.project.interview_ai.ai.service.ResumeAIService;
import com.project.interview_ai.exception.AIProcessingException;
import com.project.interview_ai.resume.analysis.dto.ResumeAnalysisResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class GeminiResumeAIService implements ResumeAIService {

    private final Client geminiClient;

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();



    @Override
    public ResumeAnalysisResponse analyzeResume(String resumeText) {

        try {

            // Build prompt
            String prompt = ResumePromptBuilder.build(resumeText);

            // Configure the Gemini API to respond strictly in structured JSON
            GenerateContentConfig config = GenerateContentConfig.builder()
                    .responseMimeType("application/json")
                    .build();

            String responseJson = geminiClient.models
                    .generateContent(
                            "gemini-2.5-flash",
                            prompt,
                            config
                    )
                    .text();

            return OBJECT_MAPPER.readValue(
                    responseJson,
                    ResumeAnalysisResponse.class
            );

        } catch (JsonProcessingException ex) {

            log.error(
                    "Failed to parse Gemini response.",
                    ex
            );

            throw new AIProcessingException(
                    "Invalid response received from AI."
            );

        } catch (Exception ex) {

            log.error(
                    "Gemini API failed.",
                    ex
            );

            throw new AIProcessingException(
                    "Unable to analyze resume."
            );

        }

    }


}