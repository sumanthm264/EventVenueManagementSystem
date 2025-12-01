package com.example.event.service;

import com.example.event.model.Booking;
import com.example.event.model.Venue;
import com.example.event.repository.BookingRepository;
import com.example.event.repository.VenueRepository;
import com.example.event.service.impl.BookingServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private VenueRepository venueRepository;

    @InjectMocks
    private BookingServiceImpl bookingService;

    @Test
    void createBooking_withUnavailableVenue_throws() {
        Booking b = new Booking();
        Venue v = new Venue();
        v.setVenueId(1L);
        b.setVenue(v);

        Venue stored = new Venue();
        stored.setVenueId(1L);
        stored.setStatus(Venue.Status.BOOKED);

        when(venueRepository.findById(1L)).thenReturn(Optional.of(stored));

        assertThrows(RuntimeException.class, () -> bookingService.createBooking(b));
    }

    @Test
    void createBooking_success_setsStatusConfirmed() {
        Booking b = new Booking();
        Venue v = new Venue();
        v.setVenueId(1L);
        b.setVenue(v);
        b.setEventDate(LocalDate.now());

        Venue stored = new Venue();
        stored.setVenueId(1L);
        stored.setStatus(Venue.Status.AVAILABLE);

        when(venueRepository.findById(1L)).thenReturn(Optional.of(stored));
        when(bookingRepository.save(any(Booking.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        Booking saved = bookingService.createBooking(b);
        assertEquals(Booking.Status.CONFIRMED, saved.getStatus());
    }
}
