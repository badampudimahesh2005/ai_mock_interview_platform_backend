package com.project.interview_ai.ai.prompt;

public class ResumePromptBuilder {

    private ResumePromptBuilder(){}

    public static String build(String resumeText){

        return """
You are an experienced ATS reviewer and senior software engineer.

Analyze the following resume.

Return ONLY valid JSON.

Schema:

{
  "atsScore": number,
  "strengths": [],
  "weaknesses": [],
  "missingSkills": [],
  "suggestions": []
}

Resume:

""" + resumeText;

    }

}