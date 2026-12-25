package com.ticketly.ticketing.service;

import com.ticketly.ticketing.dto.SectionRequest;
import com.ticketly.ticketing.dto.SectionResponse;
import com.ticketly.ticketing.entity.SeatingType;
import com.ticketly.ticketing.entity.Venue;
import com.ticketly.ticketing.entity.VenueSeat;
import com.ticketly.ticketing.entity.VenueSection;
import com.ticketly.ticketing.exception.BusinessRuleException;
import com.ticketly.ticketing.exception.ResourceNotFoundException;
import com.ticketly.ticketing.repository.VenueRepository;
import com.ticketly.ticketing.repository.VenueSeatRepository;
import com.ticketly.ticketing.repository.VenueSectionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class VenueLayoutService {

    private final VenueRepository venueRepository;
    private final VenueSectionRepository venueSectionRepository;
    private final VenueSeatRepository venueSeatRepository;

    public VenueLayoutService(VenueRepository venues, VenueSectionRepository sections,
                              VenueSeatRepository seats) {
        this.venueRepository = venues;
        this.venueSectionRepository = sections;
        this.venueSeatRepository = seats;
    }

    @Transactional
    public SectionResponse addSection(Long venueId, SectionRequest req) {
        Venue venue = venueRepository.findById(venueId)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found: " + venueId));
        if (venue.getSeatingType() != SeatingType.RESERVED) {
            throw new BusinessRuleException("Only reserved-seating venues have sections");
        }

        VenueSection section = venueSectionRepository.save(new VenueSection(venue, req.name().trim()));

        List<VenueSeat> generated = new ArrayList<>();
        for (int r = 0; r < req.rows(); r++) {
            String rowLabel = String.valueOf((char) ('A' + r));
            for (int s = 1; s <= req.seatsPerRow(); s++) {
                generated.add(new VenueSeat(section, rowLabel, s));
            }
        }
        venueSeatRepository.saveAll(generated);
        venue.addCapacity(generated.size());   // dirty checking updates the venue

        return new SectionResponse(section.getId(), section.getName(), generated.size());
    }

    @Transactional(readOnly = true)
    public List<SectionResponse> listSections(Long venueId) {
        return venueSectionRepository.findByVenueId(venueId).stream()
                .map(s -> new SectionResponse(s.getId(), s.getName(), venueSeatRepository.countBySectionId(s.getId())))
                .toList();
    }
}
