package com.ticketly.ticketing.dto;

import com.ticketly.ticketing.entity.Role;
import jakarta.validation.constraints.NotNull;

public record RoleChangeRequest(@NotNull(message = "Role is required") Role role) {}
