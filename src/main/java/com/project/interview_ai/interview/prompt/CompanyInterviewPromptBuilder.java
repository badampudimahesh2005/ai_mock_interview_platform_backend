package com.project.interview_ai.interview.prompt;

import com.project.interview_ai.interview.context.InterviewGenerationContext;
import com.project.interview_ai.interview.dto.GenerateInterviewRequest;
import com.project.interview_ai.interview.enums.InterviewMode;

import org.springframework.stereotype.Component;

@Component
public class CompanyInterviewPromptBuilder implements InterviewPromptBuilder {

    @Override
    public InterviewMode getMode() {return InterviewMode.COMPANY;}

    @Override
    public String buildPrompt(InterviewGenerationContext context) {

        GenerateInterviewRequest request = context.getRequest();

        return """
You are a Senior %s interviewer.

Generate exactly %d interview questions.

Company:
%s

Target Role:
%s

Difficulty:
%s

Instructions:

1. Follow %s interview style.

2. Ask conceptual questions.

3. Ask practical questions.

4. Do NOT ask coding problems.

5. Do NOT provide answers.

6. Questions should resemble actual %s interviews.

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
""".formatted(
                request.getCompany(),
                request.getNumberOfQuestions(),
                request.getCompany(),
                request.getTargetRole(),
                request.getDifficulty().name(),
                request.getCompany(),
                request.getCompany()
        );

    }

}