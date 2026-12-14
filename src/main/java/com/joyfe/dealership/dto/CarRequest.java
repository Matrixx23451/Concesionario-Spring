package com.joyfe.dealership.dto;

import com.joyfe.dealership.model.FuelType;

import java.time.LocalDate;

// DTO de entrada para alta de coche: el id lo asigna el repositorio.
public record CarRequest(
        String model,
        FuelType fuelType,
        double price,
        int year,
        LocalDate registrationDate,
        Long dealershipId
) {
}
