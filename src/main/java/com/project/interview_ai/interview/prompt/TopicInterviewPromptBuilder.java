package com.project.interview_ai.interview.prompt;

import com.project.interview_ai.interview.context.InterviewGenerationContext;
import com.project.interview_ai.interview.dto.GenerateInterviewRequest;
import com.project.interview_ai.interview.enums.InterviewMode;
import com.project.interview_ai.resume.analysis.entity.ResumeAnalysis;
import com.project.interview_ai.resume.entity.Resume;
import org.springframework.stereotype.Component;

@Component
public class TopicInterviewPromptBuilder implements InterviewPromptBuilder {

    @Override
    public InterviewMode getMode() {

        return InterviewMode.TOPIC;

    }

    @Override
    public String buildPrompt(InterviewGenerationContext context) {

        GenerateInterviewRequest request = context.getRequest();

        return """
You are a Senior Technical Interviewer.

Generate exactly %d interview questions.

Topic:
%s

Difficulty:
%s

Instructions:

1. Cover beginner to advanced concepts.

2. Include scenario-based questions.

3. Do NOT ask coding questions.

4. Do NOT provide answers.

5. Focus only on %s.

Return ONLY valid JSON.

Schema:

{
  "title":"",
  "questions":[
      {
          "order":1,
          "question":"",
          "category":"",
          "difficulty":""
      }
  ]
}
"""
                .formatted(
                        request.getNumberOfQuestions(),
                        request.getTopic(),
                        request.getDifficulty().name(),
                        request.getTopic()
                );

    }

}