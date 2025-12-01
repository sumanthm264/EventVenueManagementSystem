package com.example.event.service.impl;

import com.example.event.model.Booking;
import com.example.event.model.User;
import com.example.event.model.Venue;
import com.example.event.repository.BookingRepository;
import com.example.event.repository.VenueRepository;
import com.example.event.service.BookingService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final VenueRepository venueRepository;

    public BookingServiceImpl(BookingRepository bookingRepository,
                              VenueRepository venueRepository) {
        this.bookingRepository = bookingRepository;
        this.venueRepository = venueRepository;
    }

    @Override
    public Booking createBooking(Booking booking) {
        if (booking.getVenue() == null || booking.getVenue().getVenueId() == null) {
            throw new RuntimeException("Venue is required");
        }
        Venue venue = venueRepository.findById(booking.getVenue().getVenueId())
                .orElseThrow(() -> new RuntimeException("Venue not found"));
        if (venue.getStatus() != Venue.Status.AVAILABLE) {
            throw new RuntimeException("Venue not available");
        }
        booking.setVenue(venue);
        booking.setStatus(Booking.Status.CONFIRMED);
        return bookingRepository.save(booking);
    }

    @Override
    public Booking updateBooking(Long bookingId, Booking updated) {
        Booking existing = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        existing.setEventDate(updated.getEventDate());
        existing.setEventType(updated.getEventType());
        existing.setStatus(updated.getStatus());
        return bookingRepository.save(existing);
    }

    @Override
    public Booking getBookingDetails(Long bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    @Override
    public void cancelBooking(Long bookingId) {
        Booking existing = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        existing.setStatus(Booking.Status.CANCELLED);
        bookingRepository.save(existing);
    }

    @Override
    public List<Booking> getBookingsForUser(User user) {
        return bookingRepository.findByCustomer(user);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}
