package com.joyfe.dealership.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class DealershipHasCarsException extends DealershipException {

    public DealershipHasCarsException(Long dealershipId, int cars) {
        super("El concesionario " + dealershipId + " tiene " + cars + " coche(s) asociado(s) y no se puede eliminar");
    }
}
