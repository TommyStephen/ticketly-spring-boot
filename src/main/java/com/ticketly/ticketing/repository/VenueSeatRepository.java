package com.ticketly.ticketing.repository;

import com.ticketly.ticketing.entity.VenueSeat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VenueSeatRepository extends JpaRepository<VenueSeat, Long> {
    long countBySectionId(Long sectionId);
}
