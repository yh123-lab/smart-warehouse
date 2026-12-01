package com.smartwarehouse.common;

/**
 * Business rule violation, mapped to HTTP 400 by GlobalExceptionHandler.
 */
public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}