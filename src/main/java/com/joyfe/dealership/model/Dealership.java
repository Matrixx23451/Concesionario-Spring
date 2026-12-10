package com.joyfe.dealership.model;

public record Dealership(
        Long id,
        String name,
        String city,
        int foundedYear,
        DealershipType type,
        boolean openWeekends
) {
}
