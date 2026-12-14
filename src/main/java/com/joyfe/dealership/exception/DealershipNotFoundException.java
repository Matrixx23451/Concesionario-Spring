package com.joyfe.dealership.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// @ResponseStatus hace que Spring devuelva 404 en lugar de 500 al lanzarse desde el servicio.
@ResponseStatus(HttpStatus.NOT_FOUND)
public class DealershipNotFoundException extends DealershipException {

    public DealershipNotFoundException(Long dealershipId) {
        super("No existe ningún concesionario con id " + dealershipId);
    }
}
