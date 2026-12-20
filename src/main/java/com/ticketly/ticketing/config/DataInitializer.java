package com.ticketly.ticketing.config;


/*Someone has to be the first admin, and public registration
can't create one. Seed it at startup.*/

import com.ticketly.ticketing.entity.Role;
import com.ticketly.ticketing.entity.User;
import com.ticketly.ticketing.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final String adminEmail;
    private final String adminPassword;

    public DataInitializer(UserRepository repository, PasswordEncoder encoder,
                           @Value("${app.admin.email}") String adminEmail,
                           @Value("${app.admin.password}") String adminPassword) {
        this.repository = repository;
        this.encoder = encoder;
        this.adminEmail = adminEmail;
        this.adminPassword = adminPassword;
    }

    @Override
    public void run(String... args) {
        if (!repository.existsByEmail(adminEmail)) {
            repository.save(new User("Administrator", adminEmail,
                    encoder.encode(adminPassword), Role.ADMIN));
        }
    }
}