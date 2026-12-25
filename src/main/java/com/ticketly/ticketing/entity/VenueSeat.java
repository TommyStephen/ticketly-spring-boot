package com.ticketly.ticketing.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "venue_seats",
        uniqueConstraints = @UniqueConstraint(columnNames = {"section_id", "rowLabel", "seatNumber"}))
public class VenueSeat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "section_id")
    private VenueSection section;

    @Column(nullable = false)
    private String rowLabel;

    @Column(nullable = false)
    private int seatNumber;

    protected VenueSeat() {}
    public VenueSeat(VenueSection section, String rowLabel, int seatNumber) {
        this.section = section; this.rowLabel = rowLabel; this.seatNumber = seatNumber;
    }

    public Long getId() { return id; }
    public String getRowLabel() { return rowLabel; }
    public int getSeatNumber() { return seatNumber; }
}
