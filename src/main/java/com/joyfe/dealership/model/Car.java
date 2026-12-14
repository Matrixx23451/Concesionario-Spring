package com.joyfe.dealership.model;

import java.time.LocalDate;

// Recurso secundario: pertenece a un concesionario mediante dealershipId.
public record Car(
        Long id,
        String model,
        FuelType fuelType,
        double price,
        int year,
        LocalDate registrationDate,
        Long dealershipId
) {
}
