package com.ticketly.ticketing.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "venues")
public class Venue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String city;

    private String address;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeatingType seatingType;

    @Column(nullable = false)
    private int capacity;

    protected Venue() {}   // required by JPA

    public Venue(String name, String city, String address,
                 SeatingType seatingType, int capacity) {
        this.name = name;
        this.city = city;
        this.address = address;
        this.seatingType = seatingType;
        this.capacity = capacity;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getCity() { return city; }
    public String getAddress() { return address; }
    public SeatingType getSeatingType() { return seatingType; }
    public int getCapacity() { return capacity; }
    public void addCapacity(int seats) { this.capacity += seats; }

    public void changeCapacity(int capacity) {
        this.capacity = capacity; }

    public void update(String name, String city, String address,
                       int capacity) {
        this.name = name;
        this.city = city;
        this.address = address;
        this.capacity = capacity;
    }
}