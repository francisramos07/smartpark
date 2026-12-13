package com.smartpark.exam.franciscoramos.common.exception;

import org.springframework.http.HttpStatus;

public class NotFoundException extends SmartParkException {

    public NotFoundException(String message) {
        super(HttpStatus.NOT_FOUND, message);
    }
}
