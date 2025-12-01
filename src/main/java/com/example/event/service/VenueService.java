package com.example.event.service;

import com.example.event.model.Venue;

import java.util.List;

public interface VenueService {
    Venue addVenue(Venue venue);
    Venue updateVenue(Long id, Venue venue);
    Venue getVenueDetails(Long id);
    List<Venue> getAvailableVenues();
    List<Venue> getAllVenues();
}
