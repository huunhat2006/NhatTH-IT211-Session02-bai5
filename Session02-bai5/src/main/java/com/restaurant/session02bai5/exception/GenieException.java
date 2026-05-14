package com.restaurant.session02bai5.exception;

import org.springframework.http.HttpStatus;

public class GenieException extends RuntimeException {
    private HttpStatus status;
    public GenieException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
    public HttpStatus getStatus() { return status; }
}