package com.example.event.service.impl;

import com.example.event.model.SupportTicket;
import com.example.event.model.User;
import com.example.event.repository.SupportTicketRepository;
import com.example.event.service.SupportService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SupportServiceImpl implements SupportService {

    private final SupportTicketRepository supportTicketRepository;

    public SupportServiceImpl(SupportTicketRepository supportTicketRepository) {
        this.supportTicketRepository = supportTicketRepository;
    }

    @Override
    public SupportTicket createTicket(SupportTicket ticket) {
        ticket.setTicketStatus(SupportTicket.Status.OPEN);
        ticket.setCreatedDate(LocalDate.now());
        return supportTicketRepository.save(ticket);
    }

    @Override
    public SupportTicket getTicketDetails(Long ticketId) {
        return supportTicketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
    }

    @Override
    public SupportTicket resolveTicket(Long ticketId) {
        SupportTicket ticket = supportTicketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        ticket.setTicketStatus(SupportTicket.Status.RESOLVED);
        ticket.setResolvedDate(LocalDate.now());
        return supportTicketRepository.save(ticket);
    }

    @Override
    public List<SupportTicket> getTicketsForUser(User user) {
        return supportTicketRepository.findByCustomer(user);
    }

    @Override
    public List<SupportTicket> getAllTickets() {
        return supportTicketRepository.findAll();
    }
}
