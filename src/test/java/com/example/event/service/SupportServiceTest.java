package com.example.event.service;

import com.example.event.model.SupportTicket;
import com.example.event.repository.SupportTicketRepository;
import com.example.event.service.impl.SupportServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class SupportServiceTest {

    @Mock
    private SupportTicketRepository supportTicketRepository;

    @InjectMocks
    private SupportServiceImpl supportService;

    @Test
    void createTicket_setsOpenStatus() {
        SupportTicket t = new SupportTicket();
        when(supportTicketRepository.save(any(SupportTicket.class)))
                .thenAnswer(inv -> inv.getArgument(0));
        SupportTicket saved = supportService.createTicket(t);
        assertEquals(SupportTicket.Status.OPEN, saved.getTicketStatus());
    }

    @Test
    void resolveTicket_setsResolvedStatus() {
        SupportTicket t = new SupportTicket();
        t.setTicketId(1L);
        t.setTicketStatus(SupportTicket.Status.OPEN);

        when(supportTicketRepository.findById(1L)).thenReturn(Optional.of(t));
        when(supportTicketRepository.save(any(SupportTicket.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        SupportTicket result = supportService.resolveTicket(1L);
        assertEquals(SupportTicket.Status.RESOLVED, result.getTicketStatus());
    }
}
