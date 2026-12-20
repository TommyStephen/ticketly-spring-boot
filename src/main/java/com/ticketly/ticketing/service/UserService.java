package com.ticketly.ticketing.service;

import com.ticketly.ticketing.dto.RegisterRequest;
import com.ticketly.ticketing.dto.UserResponse;
import com.ticketly.ticketing.entity.Role;
import com.ticketly.ticketing.entity.User;
import com.ticketly.ticketing.exception.DuplicateResourceException;
import com.ticketly.ticketing.exception.ResourceNotFoundException;
import com.ticketly.ticketing.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;

    public UserService(UserRepository repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    @Transactional
    public UserResponse register(RegisterRequest req) {
        String email = req.email().trim().toLowerCase();
        if (repository.existsByEmail(email)) {
            throw new DuplicateResourceException("Email already registered");
        }
        User user = new User(req.fullName().trim(), email,
                encoder.encode(req.password()), Role.CUSTOMER);
        return UserResponse.from(repository.save(user));
    }
    /* Everyone who registers publicly becomes a CUSTOMER.
    Organisers are promoted by an admin. Keep changeRole in the service
    for now. We'll expose it as an admin-only endpoint once Security is in
    place, because without it anyone could call it.*/
    @Transactional
    public UserResponse changeRole(Long id, Role role) {
        User user = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
        user.changeRole(role);
        return UserResponse.from(user);
    }
}
