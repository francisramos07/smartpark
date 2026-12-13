package com.smartpark.exam.franciscoramos.common.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public abstract class SmartParkException extends RuntimeException {

    private final HttpStatus status;

    protected SmartParkException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }
}
