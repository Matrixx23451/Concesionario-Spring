package com.joyfe.dealership.dto;

import com.joyfe.dealership.model.FuelType;

import java.time.LocalDate;

// DTO de salida: enriquece la respuesta con dealershipName sin exponer el modelo interno.
public record CarResponse(
        Long id,
        String model,
        FuelType fuelType,
        double price,
        int year,
        LocalDate registrationDate,
        Long dealershipId,
        String dealershipName
) {
}
