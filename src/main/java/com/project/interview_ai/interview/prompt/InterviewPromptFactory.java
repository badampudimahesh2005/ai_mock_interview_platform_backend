package com.project.interview_ai.interview.prompt;

import com.project.interview_ai.interview.enums.InterviewMode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class InterviewPromptFactory {

    private final List<InterviewPromptBuilder> builders;

    public InterviewPromptBuilder getBuilder(InterviewMode mode) {

        return builders.stream()
                .filter(builder ->
                        builder.getMode() == mode
                )
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Unsupported interview mode : " + mode
                        )
                );

    }

}