package com.ticketly.ticketing.service;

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

    public VenueService(VenueRepository repository) {   // constructor injection
        this.repository = repository;
    }

    @Transactional
    public VenueResponse create(VenueRequest req) {
        Venue saved = repository.save(new Venue(req.name(), req.city(), req.address()));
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
        venue.update(req.name(), req.city(), req.address());   // dirty checking saves it
        return VenueResponse.from(venue);
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(find(id));
    }

    
}
