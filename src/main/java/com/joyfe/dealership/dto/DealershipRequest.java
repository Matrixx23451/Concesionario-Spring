package com.joyfe.dealership.dto;

import com.joyfe.dealership.model.DealershipType;

public record DealershipRequest(
        String name,
        String city,
        int foundedYear,
        DealershipType type,
        boolean openWeekends
) {
}
