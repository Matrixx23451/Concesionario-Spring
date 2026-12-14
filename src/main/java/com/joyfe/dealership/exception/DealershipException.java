package com.joyfe.dealership.exception;

// Excepción base del dominio: es unchecked (hereda de RuntimeException).
public abstract class DealershipException extends RuntimeException {

    protected DealershipException(String message) {
        super(message);
    }
}
