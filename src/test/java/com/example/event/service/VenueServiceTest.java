package com.example.event.service;

import com.example.event.model.Venue;
import com.example.event.repository.VenueRepository;
import com.example.event.service.impl.VenueServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class VenueServiceTest {

    @Mock
    private VenueRepository venueRepository;

    @InjectMocks
    private VenueServiceImpl venueService;

    @Test
    void addVenue_setsDefaultStatusIfNull() {
        Venue v = new Venue();
        v.setVenueName("Hall A");
        v.setPricePerDay(BigDecimal.TEN);

        when(venueRepository.save(any(Venue.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        Venue saved = venueService.addVenue(v);

        assertEquals(Venue.Status.AVAILABLE, saved.getStatus());
        verify(venueRepository).save(saved);
    }

    @Test
    void getVenueDetails_throwsWhenNotFound() {
        when(venueRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> venueService.getVenueDetails(1L));
    }

    @Test
    void getAvailableVenues_callsRepository() {
        when(venueRepository.findByStatus(Venue.Status.AVAILABLE))
                .thenReturn(List.of());
        List<Venue> result = venueService.getAvailableVenues();
        assertNotNull(result);
        verify(venueRepository).findByStatus(Venue.Status.AVAILABLE);
    }
}
