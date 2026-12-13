package com.smartpark.exam.franciscoramos.common.exception;

import org.springframework.http.HttpStatus;

public class ConflictException extends SmartParkException {

    public ConflictException(String message) {
        super(HttpStatus.CONFLICT, message);
    }
}
