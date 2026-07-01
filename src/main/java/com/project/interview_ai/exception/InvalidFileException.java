package com.project.interview_ai.exception;

public class InvalidFileException extends RuntimeException {

    public InvalidFileException(
            String message
    ) {
        super(message);
    }

}