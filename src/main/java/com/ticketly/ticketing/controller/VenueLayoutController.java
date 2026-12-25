package com.ticketly.ticketing.controller;

import com.ticketly.ticketing.dto.SectionRequest;
import com.ticketly.ticketing.dto.SectionResponse;
import com.ticketly.ticketing.service.VenueLayoutService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/venues/{venueId}/sections")
public class VenueLayoutController {

    private final VenueLayoutService service;
    public VenueLayoutController(VenueLayoutService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<SectionResponse> add(@PathVariable Long venueId,
                                               @Valid @RequestBody SectionRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addSection(venueId, req));
    }

    @GetMapping
    public List<SectionResponse> list(@PathVariable Long venueId) {
        return service.listSections(venueId);
    }
}
