package com.joyfe.dealership.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidCarDataException extends DealershipException {

    public InvalidCarDataException(String message) {
        super(message);
    }
}
