package com.joyfe.dealership.model;

// Recurso principal: los record son inmutables y generan constructor, getters y equals/hashCode.
public record Dealership(
        Long id,
        String name,
        String city,
        int foundedYear,
        DealershipType type,
        boolean openWeekends
) {
}
