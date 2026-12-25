package com.ticketly.ticketing.dto;

import com.ticketly.ticketing.entity.SeatingType;
import com.ticketly.ticketing.entity.Venue;

public record VenueResponse(Long id, String name, String city, String address,
                            SeatingType seatingType, int capacity) {
    public static VenueResponse from(Venue v) {
        return new VenueResponse(v.getId(), v.getName(), v.getCity(), v.getAddress(),
                v.getSeatingType(), v.getCapacity());
    }
}
