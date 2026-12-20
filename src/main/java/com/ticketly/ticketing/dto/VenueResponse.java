package com.ticketly.ticketing.dto;

import com.ticketly.ticketing.entity.Venue;

public record VenueResponse(Long id, String name, String city, String address) {
    public static VenueResponse from(Venue v) {
        return new VenueResponse(v.getId(), v.getName(), v.getCity(), v.getAddress());
    }
}
