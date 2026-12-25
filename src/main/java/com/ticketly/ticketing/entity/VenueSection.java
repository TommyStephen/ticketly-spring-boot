package com.ticketly.ticketing.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "venue_sections")
public class VenueSection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "venue_id")
    private Venue venue;

    @Column(nullable = false)
    private String name;

    protected VenueSection() {}
    public VenueSection(Venue venue, String name) { this.venue = venue; this.name = name; }

    public Long getId() { return id; }
    public Venue getVenue() { return venue; }
    public String getName() { return name; }
}
