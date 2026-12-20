package com.ticketly.ticketing.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ticketly.ticketing.entity.Venue;

public interface VenueRepository extends JpaRepository<Venue, Long> {
    Page<Venue> findByCityContainingIgnoreCase(String city, Pageable pageable);
}
