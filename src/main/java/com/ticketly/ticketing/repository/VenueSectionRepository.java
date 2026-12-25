package com.ticketly.ticketing.repository;

import com.ticketly.ticketing.entity.VenueSection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VenueSectionRepository extends JpaRepository<VenueSection, Long> {
    List<VenueSection> findByVenueId(Long venueId);
}
