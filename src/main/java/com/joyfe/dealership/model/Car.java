package com.joyfe.dealership.model;

import java.time.LocalDate;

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
