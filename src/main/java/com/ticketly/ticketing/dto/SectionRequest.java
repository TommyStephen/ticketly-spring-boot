package com.ticketly.ticketing.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record SectionRequest(
        @NotBlank(message = "Section name is required")
        String name,

        @Min(value = 1, message = "At least 1 row")
        @Max(value = 26, message = "Maximum 26 rows")
        int rows,

        @Min(value = 1, message = "At least 1 seat per row")
        @Max(value = 100, message = "Maximum 100 seats per row")
        int seatsPerRow) {}
