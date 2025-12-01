package com.example.event.repository;

import com.example.event.model.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VenueRepository extends JpaRepository<Venue, Long> {
    List<Venue> findByStatus(Venue.Status status);
    List<Venue> findByLocationAndStatus(String location, Venue.Status status);
}
