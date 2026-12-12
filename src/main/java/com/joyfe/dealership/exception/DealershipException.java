package com.joyfe.dealership.exception;

public abstract class DealershipException extends RuntimeException {

    protected DealershipException(String message) {
        super(message);
    }
}
