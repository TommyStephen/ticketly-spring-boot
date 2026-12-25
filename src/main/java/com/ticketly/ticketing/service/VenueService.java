package com.ticketly.ticketing.service;

import com.ticketly.ticketing.entity.SeatingType;
import com.ticketly.ticketing.exception.BusinessRuleException;
import com.ticketly.ticketing.exception.DuplicateResourceException;
import com.ticketly.ticketing.repository.VenueSectionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ticketly.ticketing.dto.VenueRequest;
import com.ticketly.ticketing.dto.VenueResponse;
import com.ticketly.ticketing.entity.Venue;
import com.ticketly.ticketing.exception.ResourceNotFoundException;
import com.ticketly.ticketing.repository.VenueRepository;

@Service
public class VenueService {

    private final VenueRepository repository;
    private final VenueSectionRepository venueSectionRepository;

    public VenueService(VenueRepository repository,
                        VenueSectionRepository venueSectionRepository) {   // constructor injection
        this.repository = repository;
        this.venueSectionRepository = venueSectionRepository;
    }

    @Transactional
    public VenueResponse create(VenueRequest req) {

        int capacity = 0;   // reserved venues grow as sections are added
        if (req.seatingType() == SeatingType.GENERAL_ADMISSION) {
            if (req.capacity() == null || req.capacity() < 1) {
                throw new BusinessRuleException("Capacity is required for general admission venues");
            }
            capacity = req.capacity();
        }
        Venue saved = repository.save(new Venue(req.name(), req.city(), req.address(),
                req.seatingType(), capacity));
        return VenueResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public Page<VenueResponse> search(String city, Pageable pageable) {
        return repository.findByCityContainingIgnoreCase(city == null ? "" : city, pageable)
                         .map(VenueResponse::from);
    }
    
    private Venue find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found: " + id));
    }

    @Transactional(readOnly = true)
    public VenueResponse get(Long id) {
        return VenueResponse.from(find(id));
    }

    @Transactional
    public VenueResponse update(Long id, VenueRequest req) {
        Venue venue = find(id);
        venue.update(req.name(), req.city(), req.address(),req.capacity());   // dirty checking saves it
        return VenueResponse.from(venue);
    }

    @Transactional
    public void delete(Long id) {

        if (!venueSectionRepository.findByVenueId(id).isEmpty()) {
            throw new DuplicateResourceException("Venue has sections and cannot be deleted");
        }
        repository.delete(find(id));
    }

    
}
