package com.joyfe.dealership.dto;

import com.joyfe.dealership.model.DealershipType;

// DTO de entrada: nunca incluye el id porque lo genera el servidor.
public record DealershipRequest(
        String name,
        String city,
        int foundedYear,
        DealershipType type,
        boolean openWeekends
) {
}
