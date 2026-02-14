package com.example.demo.application.dto.response;

import java.time.Instant;

public class ApiResponse<T> {

    private Instant timestamp;
    private int status;
    private String message;
    private T data;
    private String path;

    public ApiResponse() {
    }

    public ApiResponse(Instant timestamp, int status, String message, T data) {
        this.timestamp = timestamp;
        this.status = status;
        this.message = message;
        this.data = data;
    }

    public static <T> ApiResponse<T> ok(int status, String message, T data) {
        return new ApiResponse<>(
                Instant.now(),
                status,
                message,
                data
        );
    }

    // getters e setters
    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
