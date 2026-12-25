package com.ticketly.ticketing.dto;

import com.ticketly.ticketing.entity.SeatingType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VenueRequest(
        @NotBlank(message = "Name is required") String name,
        @NotBlank(message = "City is required") String city,
        String address,
        @NotNull(message = "Seating type is required") SeatingType seatingType,
        Integer capacity) {}   // required only for GENERAL_ADMISSION
