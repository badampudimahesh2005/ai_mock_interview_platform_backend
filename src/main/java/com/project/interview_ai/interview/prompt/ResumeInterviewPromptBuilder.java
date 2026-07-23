package com.project.interview_ai.interview.prompt;

import com.project.interview_ai.interview.context.InterviewGenerationContext;
import com.project.interview_ai.interview.dto.GenerateInterviewRequest;
import com.project.interview_ai.interview.enums.InterviewMode;
import com.project.interview_ai.resume.analysis.entity.ResumeAnalysis;
import com.project.interview_ai.resume.entity.Resume;
import org.springframework.stereotype.Component;

@Component
public class ResumeInterviewPromptBuilder implements InterviewPromptBuilder {

    @Override
    public InterviewMode getMode() {
        return InterviewMode.RESUME;
    }

    @Override
    public String buildPrompt(InterviewGenerationContext context) {

        GenerateInterviewRequest request = context.getRequest();

        Resume resume = context.getResume();

        ResumeAnalysis analysis = context.getAnalysis();

        return """
You are a Senior Technical Interviewer.

Generate exactly %d interview questions.

Target Role:
%s

Difficulty:
%s

Candidate Resume:
%s

Candidate Strengths:
%s

Candidate Weaknesses:
%s

Instructions:

1. Ask questions based on projects.
2. Ask questions based on skills.
3. Ask resume discussion questions.
4. Ask Java/Spring questions if mentioned.
5. Include one or two questions covering weak areas.
6. Do not ask coding problems.
7. Do not provide answers.
8. Questions should simulate a real interview.

Return ONLY valid JSON.

Schema:

{
  "title": "",
  "questions": [
    {
      "order": 1,
      "question": "",
      "category": "",
      "difficulty": ""
    }
  ]
}
""".formatted(
                request.getNumberOfQuestions(),
                request.getTargetRole(),
                request.getDifficulty().name(),
                resume.getExtractedText(),
                analysis.getStrengths(),
                analysis.getWeaknesses()
        );

    }

}