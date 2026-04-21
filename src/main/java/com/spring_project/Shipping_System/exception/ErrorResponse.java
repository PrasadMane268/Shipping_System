package com.spring_project.Shipping_System.exception;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String details;

    public ErrorResponse(LocalDateTime timestamp, int status, String error, String details) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.details = details;
    }
}

