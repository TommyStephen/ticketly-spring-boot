package com.ticketly.ticketing.dto;

import com.ticketly.ticketing.entity.Role;
import com.ticketly.ticketing.entity.User;

public record UserResponse(Long id, String fullName, String email, Role role) {

    public static UserResponse from(User u) {
        return new UserResponse(u.getId(), u.getFullName(), u.getEmail(), u.getRole());
    }
}
