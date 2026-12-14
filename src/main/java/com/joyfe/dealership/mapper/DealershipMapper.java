package com.joyfe.dealership.mapper;

import com.joyfe.dealership.dto.DealershipRequest;
import com.joyfe.dealership.dto.DealershipResponse;
import com.joyfe.dealership.model.Dealership;
import org.springframework.stereotype.Component;

// Convierte entre DTOs de concesionario y el modelo de dominio.
@Component
public class DealershipMapper {

    // El id no viene en la petición: se recibe aparte desde el repositorio o la ruta
    public Dealership toEntity(Long id, DealershipRequest request) {
        return new Dealership(
                id,
                request.name(),
                request.city(),
                request.foundedYear(),
                request.type(),
                request.openWeekends()
        );
    }

    public DealershipResponse toResponse(Dealership dealership) {
        return new DealershipResponse(
                dealership.id(),
                dealership.name(),
                dealership.city(),
                dealership.foundedYear(),
                dealership.type(),
                dealership.openWeekends()
        );
    }
}
