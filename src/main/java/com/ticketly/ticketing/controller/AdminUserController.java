package com.ticketly.ticketing.controller;

import com.ticketly.ticketing.dto.RoleChangeRequest;
import com.ticketly.ticketing.dto.UserResponse;
import com.ticketly.ticketing.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    private final UserService userService;

    public AdminUserController(UserService userService) {
        this.userService = userService; }

    @PatchMapping("/{id}/role")
    public UserResponse changeRole(@PathVariable Long id,
                                   @Valid @RequestBody RoleChangeRequest req) {
        return userService.changeRole(id, req.role());
    }
}