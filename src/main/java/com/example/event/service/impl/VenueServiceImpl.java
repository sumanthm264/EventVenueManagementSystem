package com.example.event.service.impl;

import com.example.event.model.Venue;
import com.example.event.repository.VenueRepository;
import com.example.event.service.VenueService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;

    public VenueServiceImpl(VenueRepository venueRepository) {
        this.venueRepository = venueRepository;
    }

    @Override
    public Venue addVenue(Venue venue) {
        if (venue.getStatus() == null) {
            venue.setStatus(Venue.Status.AVAILABLE);
        }
        return venueRepository.save(venue);
    }

    @Override
    public Venue updateVenue(Long id, Venue updated) {
        Venue v = venueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venue not found"));
        v.setVenueName(updated.getVenueName());
        v.setCapacity(updated.getCapacity());
        v.setLocation(updated.getLocation());
        v.setPricePerDay(updated.getPricePerDay());
        v.setStatus(updated.getStatus());
        return venueRepository.save(v);
    }

    @Override
    public Venue getVenueDetails(Long id) {
        return venueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venue not found"));
    }

    @Override
    public List<Venue> getAvailableVenues() {
        return venueRepository.findByStatus(Venue.Status.AVAILABLE);
    }

    @Override
    public List<Venue> getAllVenues() {
        return venueRepository.findAll();
    }
}
