package com.example.event.service;

import com.example.event.model.SupportTicket;
import com.example.event.model.User;

import java.util.List;

public interface SupportService {
    SupportTicket createTicket(SupportTicket ticket);
    SupportTicket getTicketDetails(Long ticketId);
    SupportTicket resolveTicket(Long ticketId);
    List<SupportTicket> getTicketsForUser(User user);
    List<SupportTicket> getAllTickets();
}
