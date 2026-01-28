package org.example.web.model;

public class ErrorResponse {
    private final String message;
    private final String error;

    public ErrorResponse(String message, String error) {
        this.message = message;
        this.error = error;
    }

    public String getMessage() { return message; }
    public String getError() { return error; }
}