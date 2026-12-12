package com.joyfe.dealership.dto;

import com.joyfe.dealership.model.FuelType;

import java.time.LocalDate;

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
