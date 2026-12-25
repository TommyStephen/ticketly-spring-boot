package com.ticketly.ticketing.service;

import com.ticketly.ticketing.dto.AuthResponse;
import com.ticketly.ticketing.dto.LoginRequest;
import com.ticketly.ticketing.dto.RegisterRequest;
import com.ticketly.ticketing.dto.UserResponse;
import com.ticketly.ticketing.entity.Role;
import com.ticketly.ticketing.entity.User;
import com.ticketly.ticketing.exception.DuplicateResourceException;
import com.ticketly.ticketing.exception.ResourceNotFoundException;
import com.ticketly.ticketing.repository.UserRepository;
import com.ticketly.ticketing.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;


    public UserService(UserRepository repository,
                       PasswordEncoder encoder,
                       AuthenticationManager authenticationManager,
                       JwtService jwtService) {
        this.repository = repository;
        this.encoder = encoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Transactional
    public UserResponse register(RegisterRequest req) {
        String email = normalizeEmail(req.email());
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

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest req) {
        System.out.println("login called for " + req.email());
        String email = normalizeEmail(req.email());

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, req.password()));  // throws if wrong

        User user = repository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return new AuthResponse(jwtService.generateToken(user), "Bearer",
                jwtService.getExpirationSeconds(), UserResponse.from(user));
    }

    @Transactional(readOnly = true)
    public UserResponse getByEmail(String email) {
        return UserResponse.from(repository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found")));
    }
    private String normalizeEmail(String email) {
        return email.trim().toLowerCase();
    }
}
